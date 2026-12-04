# REF-58 — Edição e cancelamento de doações

- `PUT /api/doacoes/{id}`: mantém doador original, exige estado `DISPONIVEL`, valida todos os campos antes de alterá-los.
- `DELETE /api/doacoes/{id}`: cancelamento lógico com motivo; retorna a doação em estado `CANCELADA` e cancela as solicitações pendentes/aprovadas associadas.
- `PATCH /api/doacoes/{id}/cancelar`: alternativa à operação de cancelamento lógico para clientes que não enviam corpo em DELETE.
- Os endpoints de `POST` e `GET` da Sprint 4 permanecem intactos.
- O serviço é transacional. O motivo deve conter 1 a 500 caracteres; edição de dados nulos retorna erro de negócio em vez de NPE.

**Segurança:** identificação do doador não equivale a autenticação; é necessário implementar autenticação/autorização no servidor antes de produção.
