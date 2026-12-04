# Roteiro de smoke test manual — Sprint 6

Os campos abaixo registram exclusivamente o que foi executado e observado na rodada de `04/12/2026` sobre as branches `main` integradas (`refeicao-solidaria-api` `b3557d6` e `refeicao-solidaria-web` `4ab42bd`), sem simular execuções de navegador ou banco.

| ID | Cenário | Resultado registrado |
|---|---|---|
| ST-01 | Assumir transporte de pedido aprovado | **Aprovado no teste isolado de regra** (Node.js v24 sobre `regrasTransportes.ts` da `main`) |
| ST-02 | Bloquear transporte sem pedido aprovado | **Aprovado no teste isolado de regra** (Node.js v24 sobre `regrasTransportes.ts` da `main`) |
| ST-03 | Bloquear outro voluntário na coleta | **Aprovado no teste isolado de regra** (Node.js v24 sobre `regrasTransportes.ts` da `main`) |
| ST-04 | Coleta → trânsito → entrega | **Aprovado no teste isolado de regra** (Node.js v24 sobre `regrasTransportes.ts` da `main`) |
| ST-05 | Aprovar/rejeitar cadastro demonstrativo | **Aprovado no teste isolado de regra** (Node.js v24 sobre `regrasAdmin.ts` da `main`) |
| ST-06 | Resolver denúncia com motivo | **Aprovado no teste isolado de regra** (Node.js v24 sobre `regrasAdmin.ts` da `main`) |
| ST-07 | Edição/cancelamento de doação | **Aprovado no teste isolado de serviço Java** (`executar_api.py` contra `main`, 10/10 cenários REF-58) |
| ST-08 | Recusa/cancelamento/restauração de saldo | **Aprovado no teste isolado de serviço Java** (`executar_api.py` contra `main`, 18/18 cenários REF-59) |
| ST-09 | Executar front no navegador | **Parcial / Bloqueado**: Vite iniciou em `http://localhost:5173/` (`VITE v8.3.8 ready in 291 ms`), mas a verificação automatizada no Chrome não conectou porque a depuração remota (`DevToolsActivePort`) estava desabilitada |
| ST-10 | HTTP real da API | **Não executado**: bloqueado pela ausência de PostgreSQL ativo na porta `5444` |
| ST-11 | PostgreSQL e migrations | **Bloqueado / Não executado**: Docker Desktop não estava em execução (`Connection to localhost:5444 refused` no `ApiApplicationTests`) |
| ST-12 | Build Vite/Maven integral | **Parcial**: `npm.cmd run build` (`tsc -b && vite build`) **APROVADO** (67 módulos em `1.26s`); no Maven (`.\mvnw.cmd -o test`), os 26 fontes Java compilaram sem erros, mas `ApiApplicationTests` falhou por ausência de PostgreSQL |

Para concluir `ST-09`, `ST-10`, `ST-11` e a suíte Spring completa de `ST-12`, inicie o Docker Desktop, execute `docker compose up -d` e siga `docs/testes/homologacao-s6.md` e `docs/testes/reproduzir-s6.md`, anexando os logs e capturas reais no Jira. Resultados isolados **não** devem ser marcados como testes HTTP/integrados.
