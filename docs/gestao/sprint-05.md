# Sprint 5 — Solicitações e fluxo entre perfis

**Período planejado:** 29/11 a 01/12/2026  
**Gerente:** Nelson Nunes  
**Objetivo:** permitir que instituições encontrem alimentos disponíveis, solicitem quantidades e acompanhem o pedido, com tratamento da decisão do doador e confirmação local do recebimento.

## Distribuição

| Item | Responsável | Entrega |
|---|---|---|
| REF-41 — Story | Nelson | Buscar ofertas e solicitar alimentos |
| REF-42 — Story | Nelson | Doador examina pedidos recebidos |
| REF-43 — Story | Nelson | Instituição confirma recebimento no protótipo |
| REF-44 | Gabriel | Fluxo web com feed, minhas solicitações, pedidos recebidos e confirmação |
| REF-45 | Robson | Serviço e endpoints REST de solicitações |
| REF-46 | Matheus | Revisão dos relacionamentos JPA e consultas SQL de conferência |
| REF-47 | Jefferson | Testes das regras de negócio da API e do web |
| REF-48 | Nelson | Acompanhamento e documentação de integração |

## Dependências e integração

1. A REF-45 utiliza `Doacao`, `Solicitacao` e repositórios da Sprint 3, além da API de doações da Sprint 4.
2. A REF-44 parte do login, do painel por perfil e do cadastro local de doações já implantados no frontend.
3. A REF-46 revisa os estados e a reserva de saldo após as operações da REF-45.
4. A REF-47 concentra os testes locais e o roteiro para testes HTTP após unir as branches.

## Check-in técnico

- API de solicitações: operações de criar, listar, buscar, aprovar, recusar e cancelar implementadas no pacote da REF-45.
- Interface: novas rotas e telas vinculadas ao estado demonstrativo `localStorage` no pacote da REF-44.
- Validação isolada: **36 testes Java aprovados; 30 testes das regras TypeScript aprovados**; verificação sintática de **41 arquivos TS/TSX** sem erro de parser.
- Integração de infraestrutura: execução real de PostgreSQL, chamadas HTTP e testes em navegador **não comprovadas nesta entrega**.
- GitHub/Jira: PRs, merges, evidências gráficas e aprovação das Stories dependem das ações registradas pela equipe; este documento não registra aprovações que não foram observadas.

## Riscos mantidos

- Dados de doadores são consultados apenas no `localStorage` do mesmo navegador. Não há sincronização entre dispositivos.
- A API recebe IDs informados pelo cliente e ainda não faz autenticação real; deve permanecer em ambiente de desenvolvimento.
- O estado local `RECEBIDA` não existe no enum de solicitação do backend.
- Transações concorrentes e persistência com PostgreSQL devem ser exercitadas após integração.

## Encaminhamento

Revisar os PRs na ordem REF-45 → REF-46/REF-47 (API) e REF-44 → REF-47 (web). Demonstrar as duas jornadas separadamente; não apresentar o front-end como consumidor da API antes que isso seja implementado.
