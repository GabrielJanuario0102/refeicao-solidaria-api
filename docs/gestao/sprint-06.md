# Sprint 6 — Transporte, administração e entrega

**Período:** 02 a 06/12/2026 · **Gerente:** Gabriel Januário.

## Objetivo

Completar o fluxo demonstrativo de transportes, administração e perfil; finalizar regras da API e consolidar roteiro e validação para apresentação do Refeição Solidária.

| Item | Responsável | Produto |
|---|---|---|
| REF-49, REF-50, REF-51, REF-52 | Gabriel acompanha | Stories do ciclo final |
| REF-53 | Gabriel | README, roteiro e registro de evidências |
| REF-54 | Jefferson | Compose, datasource, relatório e consultas |
| REF-55 | Nelson | Smoke tests e homologação |
| REF-56 e REF-57 | Robson | Transportes, administração e perfil |
| REF-58 e REF-59 | Matheus | Regras REST de doações e solicitações |

## Integração e dependências

O front da Sprint 6 depende das páginas e providers das REF-40 e REF-44, especialmente `CicloDoacaoProvider` e `FluxoSolicitacoesProvider`. As rotas e o menu compartilhado devem ser integrados em uma ordem única para não perder o incremento anterior. A API depende das entidades REF-28 e serviços REF-36 e REF-45. Homologação somente após a junção de todas as branches.

## Avaliação técnica da entrega

- Arquivos de todas as frentes preparados e separados por responsáveis.
- Verificações isoladas podem ser executadas sem Docker; resultados em `docs/testes/homologacao-s6.md`.
- Pendências para validação final: teste real com PostgreSQL, Maven de aplicação completa, build Vite, rotas no navegador e PRs reais.

## Retrospectiva técnica

A divisão por sprint facilitou a identificação de dependências entre banco, API e interface. O principal limite da entrega é a diferença entre a persistência HTTP/JPA e as sessões/dados demonstrativos no navegador. Prioridade para a próxima iteração: autenticação no servidor, integração HTTP do front e homologação integrada.
