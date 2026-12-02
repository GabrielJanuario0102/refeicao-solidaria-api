# Sprint 5 — Pauta e revisão técnica

## Planejamento

- Entregar solicitação e decisão de pedidos nos dois ambientes: navegador demonstrativo e serviço REST.
- Preservar as dependências dos arquivos das Sprints 3 e 4.
- Deixar claro que a interface usa `localStorage`, não PostgreSQL.

## Revisão do incremento preparado

- REF-44: componentes e rotas separados por perfil; solicitação, decisão e recebimento locais.
- REF-45: serviço transacional, DTOs, controlador e filtros de consulta.
- REF-46: modelo de consultas, conferência de saldo e relacionamento.
- REF-47: 36 verificações Java e 30 verificações TypeScript executadas em isolamento.
- REF-48: contrato entre web e API e pontos pendentes documentados.

## Retro técnica — Pontos de atenção

O fluxo demonstrativo atende à apresentação dos estados principais, mas requer migração para backend antes de permitir operação multiusuário. O banco precisa de teste integrado de bloqueio transacional; o serviço isolado não comprova comportamento real sob duas transações concorrentes. A integração de branches e o aceite formal devem constar no Jira com PRs reais.
