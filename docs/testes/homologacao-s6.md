# REF-55 — Homologação da Sprint 6

**Data do relatório:** 04/12/2026  
**Executor:** Nelson Nunes  
**Escopo executado:** verificações isoladas de regras, compilação Java via Maven e typecheck + build de produção do frontend sobre os repositórios já integrados na `main` (`refeicao-solidaria-api` commit `b3557d6` após PR #22; `refeicao-solidaria-web` commit `4ab42bd` após PR #7).  
**Ferramentas:** Windows 11, JDK 25.0.2 (`javac --release 21`), Apache Maven 3.9.12 (`mvnw.cmd`), Python 3.14, Node.js v24.14.0, TypeScript 7.0.2 e Vite 8.3.8.

## Resultados obtidos na `main` integrada

| Grupo | Execução | Resultado | Evidência |
|---|---|---|---|
| Serviços Java da Sprint 6 | `python verificacao_isolada/executar_api.py refeicao-solidaria-api` | **28/28 aprovadas** (`T01`–`T28`) | Logs locais no pacote `verificacao_isolada/RESULTADO_API.txt` e reexecução em `04/12/2026` |
| Regras de transporte e administração | Execução das 24 asserções sobre `src/contexts/regrasAdmin.ts` e `src/contexts/regrasTransportes.ts` em Node.js v24.14.0 | **24/24 aprovadas** (`F01`–`F24`) | Execução direta dos módulos `.ts` da `main` em `04/12/2026` |
| Typecheck e build Vite do frontend | `npm.cmd run build` (`tsc -b && vite build`) em `refeicao-solidaria-web` | **Aprovado** (67 módulos em `1.26s`, 0 erros) | `dist/index.html` (`0.62 kB`), CSS (`17.34 kB`), JS (`320.57 kB`) |
| Servidor de desenvolvimento Vite | `npm.cmd run dev -- --port 5173 --strictPort` | **Iniciado** (`VITE v8.3.8 ready in 291 ms`) | `http://localhost:5173/` |
| Compilação Maven da API | `.\mvnw.cmd -o test` | **Compilado** (26 arquivos-fonte + 1 teste com `release 21`); `ApiApplicationTests.contextLoads` **falhou por ausência de PostgreSQL** | `Tests run: 1, Failures: 0, Errors: 1` (`Connection to localhost:5444 refused`) |

Os testes isolados Java (`executar_api.py`) não iniciam o Spring Boot: usam proxies em memória para repositórios e stubs das classes do framework. Os testes de regras JS executam diretamente as funções puras de `regrasAdmin.ts` e `regrasTransportes.ts`, não os componentes React no navegador. Já o `npm run build` validou tipagem completa (`tsc -b`) e empacotamento Vite de todos os 67 módulos do frontend integrado.

## Cenários cobertos nas verificações aprovadas

- Doações (`REF-58`): edição válida, preservação do doador, edição nula, dono divergente, cancelamento lógico, motivo em branco/acima de 500 caracteres, cancelamento e edição após cancelamento, listagem preservada.
- Solicitações (`REF-59`): criação pendente, recusa, motivo obrigatório, autorização declarativa do doador, cancelamento pendente, cancelamento de solicitação aprovada com restituição do saldo, outras reservas mantidas, tentativa de cancelar após retirada e repetição de ação.
- Transportes (`REF-56`): geração a partir de pedido aprovado, bloqueio por prazo, assunção, coleta, entrega, operador diferente, histórico e leitura tolerante a JSON inválido.
- Administração (`REF-57`): aprovação/rejeição de cadastros, transições inválidas, denúncia com resolução e bloqueio de segunda resolução.
- Build frontend integrado: todas as páginas, rotas, contextos e estilos (`REF-40`, `REF-44`, `REF-56`, `REF-57`) compilados sem erros pelo TypeScript 7.0.2 e Vite 8.3.8.

## Checklist de homologação integrada — pendências de ambiente

| Passo | Como verificar | Situação em 04/12/2026 |
|---|---|---|
| PostgreSQL real (`REF-54`) | Iniciar Docker Desktop, rodar `docker compose up -d` e consultar `docs/banco/auditoria-s6.sql` | **Bloqueado / Não executado**: daemon do Docker Desktop desligado (`open //./pipe/dockerDesktopLinuxEngine: The system cannot find the file specified`) |
| Maven e suíte Spring completa | `.\mvnw.cmd clean test` com PostgreSQL ativo na porta `5444` | **Parcial**: compilação dos 26 fontes Java aprovada; `ApiApplicationTests.contextLoads` falhou por `Connection to localhost:5444 refused` |
| Fluxo HTTP real da API | `.\mvnw.cmd spring-boot:run` e requisições de `docs/testes/api-doacoes.http` e `api-solicitacoes.http` | **Não executado**: depende do PostgreSQL ativo |
| Build Vite + navegação no navegador | `npm.cmd run dev` e jornada manual por papéis em `http://localhost:5173/` | **Parcial**: `npm run build` e subida do Vite aprovados; navegação automatizada no Chrome bloqueada por ausência de depuração remota (`DevToolsActivePort` ausente) |
| Segurança/autorização do servidor | Chamadas não autorizadas devem ser bloqueadas | **Pendente**: conforme documentado na Sprint 6, a API demonstrativa não possui autenticação/autorização de servidor |
| Merge/PR real das branches | Conferir GitHub e Jira | **Conferido**: `REF-53`, `REF-54`, `REF-58`, `REF-59` integrados em `refeicao-solidaria-api` (`b3557d6`); `REF-56`, `REF-57` integrados em `refeicao-solidaria-web` (`4ab42bd`); pendente apenas PR/merge da `REF-55` |

**Conclusão:** as verificações isoladas (28/28 API, 24/24 regras frontend), a compilação Java Maven (26 fontes) e o build de produção do frontend (`tsc -b && vite build`, 67 módulos) estão **aprovados** sobre a `main` integrada. A **homologação integrada com banco, HTTP e navegador** permanece pendente da inicialização do Docker Desktop (PostgreSQL na porta `5444`) e da execução manual/navegador dos cenários `ST-09` a `ST-11`.
