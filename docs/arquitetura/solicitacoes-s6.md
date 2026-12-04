# REF-59 — Recusa e cancelamento de solicitações

- `PATCH /api/solicitacoes/{id}/recusar`: somente doador responsável, apenas pedido pendente, motivo obrigatório (máx. 500 caracteres). Recusa não reduz saldo porque o pedido pendente ainda não reservou quantidade.
- `PATCH /api/solicitacoes/{id}/cancelar`: somente instituição responsável, motivo obrigatório. Pedido pendente cancela diretamente. Pedido aprovado pode cancelar **antes da etapa de retirada**: a quantidade previamente reservada é restituída ao saldo da doação, ajustando o status para `DISPONIVEL` ou `PARCIALMENTE_RESERVADA` se houver outras aprovações.
- Pedidos recusados/cancelados não aceitam nova transição. Pedidos vinculados a doação em retirada, concluída ou cancelada não podem ter saldo devolvido por esta ação.
- Repositórios com bloqueio pessimista e transações reduzem corrida entre aprovação/cancelamento. Testar o comportamento no PostgreSQL antes de produção.
- O cabeçalho HTTP não verifica a identidade de quem envia o ID: endpoint demonstrativo **não autenticado**.
