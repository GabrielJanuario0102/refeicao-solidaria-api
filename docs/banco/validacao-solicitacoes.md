# REF-46 — Registro de validação dos relacionamentos

**Escopo verificado:** serviço de solicitações compilado em JDK 21 com dublês das interfaces JPA. O cenário foi reproduzido pelo arquivo `verificacao_isolada/executar.py` da REF-47.

| ID | Verificação | Evidência observada | Resultado |
|---|---|---|---|
| BD-01 | Relação pedido → doação | DTO da solicitação mantém `idDoacao` | Conforme no teste isolado |
| BD-02 | Relação pedido → instituição | Criação exige usuário de tipo `INSTITUICAO` | Conforme no teste isolado |
| BD-03 | Doação de 40 porções, pedido de 10 | Pedido criado como `PENDENTE`, saldo 40 | Conforme no teste isolado |
| BD-04 | Aprovação de 10 | Saldo 30; status `PARCIALMENTE_RESERVADA` | Conforme no teste isolado |
| BD-05 | Nova aprovação de 30 | Saldo 0; status `TOTALMENTE_RESERVADA` | Conforme no teste isolado |
| BD-06 | Solicitar depois de esgotar | Serviço rejeitou a operação | Conforme no teste isolado |
| BD-07 | Aprovar duas vezes o mesmo pedido | Serviço rejeitou a segunda aprovação | Conforme no teste isolado |
| BD-08 | Recusar solicitação | Estado `RECUSADA`; saldo sem desconto | Conforme no teste isolado |
| BD-09 | Cancelar solicitação pendente | Estado `CANCELADA`; saldo sem desconto | Conforme no teste isolado |
| BD-10 | Consulta filtrada por IDs e status | 4 filtros exercitados | Conforme no teste isolado |

**Banco PostgreSQL:** não foi iniciado neste ambiente de validação. Não foram executados `INSERT`, `UPDATE`, `SELECT` ou `ROLLBACK` contra o container. As consultas para inspeção estão no documento `transacoes-solicitacoes.md`. Não há capturas de pgAdmin ou de `psql` anexadas.

**Encaminhamento técnico:** ao integrar a REF-45, repetir o roteiro com PostgreSQL 15-alpine e a API ativa em `localhost:8080`, com atenção especial a duas aprovações concorrentes do mesmo alimento.
