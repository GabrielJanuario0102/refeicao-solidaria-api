# Modelo de dados — doações e status

**REF-37 · Banco de dados · Robson Magalhães**  
**Base de implementação:** REF-23 (usuários), REF-28 (entidades) e REF-32 (repositórios).

## Mapeamentos conferidos

| Entidade | Tabela | Coluna-chave | Relacionamento |
|---|---|---|---|
| `Usuario` | `usuarios` | `id` | Um doador pode cadastrar várias doações |
| `Doacao` | `doacoes` | `id` | `id_doador` referencia `usuarios.id` |
| `Solicitacao` | `solicitacoes` | `id` | `id_doacao` referencia `doacoes.id` e `id_instituicao` referencia `usuarios.id` |

O modelo usa `Long` para identificadores e `EnumType.STRING` para preservar o significado dos status no banco.

Os estados da doação são `DISPONIVEL`, `PARCIALMENTE_RESERVADA`, `TOTALMENTE_RESERVADA`, `AGUARDANDO_RETIRADA`, `CONCLUIDA` e `CANCELADA`. O fluxo da Sprint 4 cria em `DISPONIVEL`, permite edição nesse estado e cancelamento de `DISPONIVEL`/`PARCIALMENTE_RESERVADA`. Reserva, retirada e conclusão são etapas de entregas posteriores.

A operação `cancelar` precisa de transação: a atualização da doação e o cancelamento das solicitações abertas devem persistir juntos. A anotação `@Transactional` cobre essa unidade lógica.

## Consultas derivadas pelo Spring Data

- `findByStatus(status)`
- `findByDoador_Id(idDoador)`
- `findByDoador_IdAndStatus(idDoador, status)`
- `findByDoacao_Id(idDoacao)` — consulta das solicitações afetadas por cancelamento

## Pontos de revisão antes da integração

- A entidade `Doacao` não possui campo próprio de motivo. Na Sprint 4, o motivo é gravado nas solicitações abertas afetadas. Se for necessário auditar cancelamentos sem solicitações, a próxima migração deve adicionar `motivo_cancelamento` e `data_cancelamento` em `doacoes`.
- O uso de `ddl-auto=update` fica restrito ao desenvolvimento. Recomenda-se migração versionada para produção.
- `idDoador` recebido no corpo da requisição não substitui autorização; deve ser confrontado com o usuário autenticado quando o backend tiver login real.
