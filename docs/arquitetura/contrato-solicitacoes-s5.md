# Contrato da API de solicitações — Sprint 5

Base: `http://localhost:8080/api/solicitacoes`.

| Método | Caminho | Uso |
|---|---|---|
| POST | `/` | Criar pedido pendente: `idDoacao`, `idInstituicao`, `quantidadeSolicitada` |
| GET | `/` | Listar; filtros opcionais `status`, `idInstituicao`, `idDoacao`, `idDoador` |
| GET | `/{id}` | Detalhar |
| PATCH | `/{id}/aprovar` | Aprovar pedido, corpo `{ "idDoador": 1 }` |
| PATCH | `/{id}/recusar` | Recusar pedido, corpo `{ "idDoador": 1, "motivo": "..." }` |
| PATCH | `/{id}/cancelar` | Cancelar pendente, corpo `{ "idInstituicao": 2, "motivo": "..." }` |

A aprovação desconta o saldo da doação dentro da mesma transação; o repositório da doação usa bloqueio pessimista na leitura de aprovação. Solicitações pendentes **não reservam saldo**. A última aprovação pode zerar o saldo e alterar o estado para `TOTALMENTE_RESERVADA`.

**Limites:** este incremento não oferece autenticação/autorização HTTP real. `idDoador` e `idInstituicao` são conferidos com os relacionamentos, mas são fornecidos pelo cliente e podem ser falsificados. Não publicar como API segura. Não há confirmação de recebimento via API nesta Sprint; a confirmação da REF-43 é local, no frontend. A regra de recusa/cancelamento após aprovação permanece fora deste incremento. O mapeamento `ApiExceptionHandler` da REF-36 converte erros de negócio em HTTP 409 e IDs ausentes em HTTP 404.
