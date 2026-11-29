# Verificação da API de doações — REF-38

**Responsável:** Matheus Eduardo · Sprint 4

## Preparação

Referência do teste: serviço `DoacaoService` da REF-36, dados JPA das Sprints 2 e 3 e contrato `docs/arquitetura/contrato-doacoes-s4.md`. Os testes isolados usam repositórios em memória para exercitar diretamente as regras de negócio. Não sobem Spring MVC, PostgreSQL nem a interface web.

## Casos cobertos na verificação isolada

| Caso | Ação | Resultado esperado | Observado | Resultado |
|---|---|---|---|
| T01 | Criar doação válida | Registro disponível | Regra conferida pela execução isolada | Passou |
| T02 | Consultar doação existente | Retorna o cadastro | Regra conferida pela execução isolada | Passou |
| T03 | Buscar doação inexistente | Exceção de recurso ausente | Regra conferida pela execução isolada | Passou |
| T04 | Listar por status | Resultado filtrado | Regra conferida pela execução isolada | Passou |
| T05 | Listar por doador | Resultado filtrado | Regra conferida pela execução isolada | Passou |
| T06 | Combinar doador e status | Usa filtro conjunto | Regra conferida pela execução isolada | Passou |
| T07 | Criar com quantidade zero | Rejeitado | Regra conferida pela execução isolada | Passou |
| T08 | Criar com validade vencida | Rejeitado | Regra conferida pela execução isolada | Passou |
| T09 | Criar com retirada vencida | Rejeitado | Regra conferida pela execução isolada | Passou |
| T10 | Retirada após validade | Rejeitado | Regra conferida pela execução isolada | Passou |
| T11 | Sem aceite de conservação | Rejeitado | Regra conferida pela execução isolada | Passou |
| T12 | Usuário não é doador | Rejeitado | Regra conferida pela execução isolada | Passou |
| T13 | Editar publicação disponível | Atualiza mantendo doador | Regra conferida pela execução isolada | Passou |
| T14 | Editar com outro doador | Rejeitado | Regra conferida pela execução isolada | Passou |
| T15 | Cancelar sem motivo | Rejeitado | Regra conferida pela execução isolada | Passou |
| T16 | Cancelar doação disponível | Status `CANCELADA` | Regra conferida pela execução isolada | Passou |
| T17 | Cancelar com solicitações abertas | Solicitações também canceladas | Regra conferida pela execução isolada | Passou |
| T18 | Cancelar doação concluída | Rejeitado | Regra conferida pela execução isolada | Passou |
| T19 | Editar doação cancelada | Rejeitado | Regra conferida pela execução isolada | Passou |
| T20 | Cancelar novamente | Rejeitado | Regra conferida pela execução isolada | Passou |

## Execução HTTP e banco

O arquivo `api-doacoes.http` traz requisições para executar pela extensão REST Client do VS Code. É necessário ter uma API iniciada, banco disponível e usuário doador cadastrado. Não há registro de status HTTP observado nesta entrega: estes cenários devem ser repetidos no ambiente integrado para comprovar os códigos `201`, `200`, `400`, `404` e `409`.

## Resultado da execução local

O compilador `javac` concluiu sem erros para as classes de domínio, repositórios, DTOs, serviço, controlador e tratamento de erros, com tipos mínimos locais no lugar das bibliotecas do Spring. Na sequência, **20 de 20 verificações passaram** com dublês em memória.

```text
OK T01 criação com status DISPONIVEL
OK T02 consulta por ID
OK T03 consulta de ID inexistente
OK T04 filtro por status
OK T05 filtro por doador
OK T06 filtro por doador e status
OK T07 quantidade inválida
OK T08 validade vencida
OK T09 retirada no passado
OK T10 retirada após validade
OK T11 sem aceite de conservação
OK T12 usuário que não é doador
OK T13 edição do anúncio disponível
OK T14 bloqueio de alteração do doador
OK T15 cancelamento sem justificativa
OK T16 cancelamento de doação disponível
OK T17 solicitações abertas canceladas na operação
OK T18 cancelamento de anúncio concluído
OK T19 edição de anúncio cancelado
OK T20 cancelamento repetido
TOTAL: 20 verificações concluídas
```

O módulo de regras do formulário local (`regrasDoacao.ts`) foi compilado com TypeScript em modo estrito e executado com Node: **21 de 21 verificações passaram**.

```text
OK F01 dados válidos
OK F02 nome vazio
OK F03 nome longo
OK F04 quantidade zero
OK F05 quantidade fracionada
OK F06 sem conservação
OK F07 sem endereço
OK F08 sem declaração
OK F09 validade vencida
OK F10 retirada vencida
OK F11 retirada após validade
OK F12 preparo depois da validade
OK F13 criação disponível
OK F14 normalização de e-mail
OK F15 edição mantém id e situação
OK F16 cancelamento registra motivo
OK F17 cancelamento exige motivo
OK F18 edição bloqueada após cancelamento
OK F19 cancelamento bloqueado após conclusão
OK F20 leitura de JSON inválido
OK F21 leitura de anúncios válidos
TOTAL: 21 verificações concluídas
```

**Conclusão do recorte testado:** regras de negócio e validação do modelo local consistentes nos cenários automatizados. **Não foram executados:** endpoints HTTP com aplicação Spring em execução, criação de tabelas/consultas reais no PostgreSQL, teste visual no navegador, execução do build React nem testes integrados do projeto. Esses passos não foram marcados como aprovados.
