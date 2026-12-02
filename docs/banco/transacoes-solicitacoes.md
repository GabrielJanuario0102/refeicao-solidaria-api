# REF-46 — Relacionamentos e transações de solicitações

## Estrutura

A tabela `solicitacoes` mantém as chaves estrangeiras `id_doacao` → `doacoes.id` e `id_instituicao` → `usuarios.id`. A solicitação começa como `PENDENTE`. A quantidade informada deve ser maior que zero e não pode superar o saldo atual da doação.

A aprovação acontece em transação no `SolicitacaoService`. A rotina carrega a solicitação para alteração, aplica bloqueio pessimista à doação (`DoacaoRepository.bloquearPorId`), verifica novamente o saldo e atualiza solicitação e doação. Com saldo positivo, a doação fica `PARCIALMENTE_RESERVADA`; se zerar, `TOTALMENTE_RESERVADA`. Pedido pendente não consome saldo. Recusa e cancelamento de pendente não descontam a quantidade.

| Operação | Situação inicial | Situação esperada |
|---|---|---|
| Solicitar 10 porções | Doação disponível com 40 | Pedido `PENDENTE`, saldo 40 |
| Aprovar pedido de 10 | Saldo 40 | Pedido `APROVADA`, saldo 30, doação `PARCIALMENTE_RESERVADA` |
| Aprovar pedido de 30 | Saldo 30 | Pedido `APROVADA`, saldo 0, doação `TOTALMENTE_RESERVADA` |
| Tentar solicitar mais 1 | Saldo 0 | Operação recusada, sem pedido adicional |
| Recusar pedido pendente | Outra doação com saldo 15 | Pedido `RECUSADA`, saldo mantido |
| Cancelar pedido pendente | Saldo mantido | Pedido `CANCELADA` |

Essas transições foram observadas nas **36 verificações isoladas** de `SolicitacaoService`, realizadas com repositórios em memória. Não equivalem a testes de transação executados no PostgreSQL.

## Consultas para conferência no PostgreSQL

```sql
-- Pedidos associados a uma doação, instituição e doador.
SELECT s.id, s.id_doacao, s.id_instituicao, d.id_doador,
       s.quantidade_solicitada, s.status, d.quantidade_disponivel,
       d.status AS status_doacao
FROM solicitacoes s
JOIN doacoes d ON d.id = s.id_doacao
ORDER BY s.id;

-- Verificar quantos pedidos foram aprovados por doação.
SELECT id_doacao, SUM(quantidade_solicitada) AS total_aprovado
FROM solicitacoes
WHERE status = 'APROVADA'
GROUP BY id_doacao
ORDER BY id_doacao;

-- Buscar saldos inconsistentes.
SELECT id, nome_alimento, quantidade_disponivel, status
FROM doacoes
WHERE quantidade_disponivel < 0
   OR (quantidade_disponivel = 0 AND status = 'DISPONIVEL');

-- Solicitações não pendentes em uma mesma instituição.
SELECT id, id_doacao, id_instituicao, quantidade_solicitada, status
FROM solicitacoes
WHERE status <> 'PENDENTE'
ORDER BY data_solicitacao DESC;
```

### Observações de integração

O campo `quantidade_disponivel` guarda o saldo, não a quantidade original. Se for necessário mostrar o total inicial doado, incluir um campo específico em outro incremento.

O bloqueio em `bloquearPorId` protege o saldo **entre aprovações que usam esse mesmo fluxo transacional**; não é garantia de serialização contra todos os outros serviços. Uma criação simultânea de pedidos pendentes da mesma instituição ainda deve ser protegida por uma regra de unicidade no banco em versões futuras. A confirmação de recebimento pertence somente ao protótipo local nesta Sprint.
