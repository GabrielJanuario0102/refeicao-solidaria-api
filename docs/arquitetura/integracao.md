# Arquitetura de integração — Situação na Sprint 5

## Fluxo web demonstrativo

O usuário se identifica pelo `AuthContext`, que armazena uma sessão local. A REF-40 guarda doações com a chave `refeicao-solidaria:anuncios:v1:<email codificado>`. A REF-44 agrega os anúncios disponíveis no mesmo navegador e persiste pedidos na chave `refeicao-solidaria:solicitacoes:v1`.

O módulo de regras valida saldo e transições de estado. A área da instituição pode criar e cancelar pedidos pendentes e confirmar pedidos aprovados. A área do doador pode aprovar ou recusar os pedidos recebidos. O estado `RECEBIDA` é exclusivamente demonstrativo. No formulário de publicações da REF-40, o saldo original não é sobrescrito pelo saldo reservado dos pedidos; o cálculo atualizado aparece nas novas páginas de solicitações.

## API REST

O backend expõe `/api/doacoes` (Sprint 4) e `/api/solicitacoes` (Sprint 5), com persistência prevista para o PostgreSQL. A aprovação bloqueia linhas de solicitação e de doação com `PESSIMISTIC_WRITE` e debita o saldo dentro da transação. As respostas retornam identificadores numéricos, enquanto o navegador usa UUIDs locais.

**Sem integração HTTP neste incremento:** não há `fetch`, `axios` ou mecanismo de login remoto ligando as telas ao backend. Não há migração automática dos dados locais para o PostgreSQL.

## Próxima integração

Será necessário criar autenticação e autorização, associar a sessão ao usuário persistido, substituir os UUIDs por IDs de API, lidar com erros HTTP, conferir a origem permitida no CORS, validar concorrência e registrar o recebimento no servidor. A Sprint 6 precisa considerar os estados divergentes do front-end e do backend.
