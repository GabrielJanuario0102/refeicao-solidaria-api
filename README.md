# Refeição Solidária — FIREFLYTECH

Aplicação acadêmica de demonstração para conectar doadores, instituições e voluntários, com painel administrativo. Desenvolvimento em seis sprints de 16/11 a 06/12/2026.

## Organização

- `refeicao-solidaria-web`: React + TypeScript + Vite. Cadastro, login, painéis, doações, solicitações, transporte e administração; operações de interface e sessão com **armazenamento local** no navegador.
- `refeicao-solidaria-api`: Java 21, Spring Boot 4.1.2, Maven e PostgreSQL via Docker Compose. Endpoints HTTP para doações e solicitações, usando Spring Data JPA. **Não há autenticação/autorização de servidor**.

## Iniciar API + banco (Windows / PowerShell)

```powershell
cd refeicao-solidaria-api
docker compose up -d
docker compose ps
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```

API: `http://localhost:8080`. PostgreSQL: host `localhost`, porta `5444`, banco `refeicaosolidaria`, usuário e senha padrão `postgres` (somente desenvolvimento). pgAdmin: `http://localhost:5051` (padrão `admin@local.dev`/`admin`).

## Iniciar frontend

```powershell
cd refeicao-solidaria-web
npm install
npm run build
npm run dev
```

A URL local é informada pelo Vite, geralmente `http://localhost:5173`.

## Demonstração por perfil

1. Página pública → login/cadastro demonstrativo.
2. Doador → publicar anúncio e avaliar solicitação recebida.
3. Instituição → consultar catálogo, solicitar porções e acompanhar a solicitação.
4. Voluntário → consultar transporte originado de solicitação aprovada, assumir, registrar coleta e entrega.
5. Administrador → analisar cadastros e denúncias demonstrativos, visualizar indicadores locais.
6. Perfil → alterar nome/telefone na sessão do navegador e conferir estados da interface.

Para alternar papéis, use o login demonstrativo no mesmo navegador. As transições e cadastros não são sincronizados com API e PostgreSQL. Mantenha o navegador aberto para a demonstração e prefira uma janela de teste isolada.

## Testes e limites

Resultados dos testes isolados executados estão em `docs/testes/homologacao-s6.md` no pacote REF-55. Testes HTTP reais, Maven e navegador/DB exigem ambiente de integração com as branches mescladas. Não publicar como sistema de produção: CORS, autenticação, autorização por papel, auditoria e armazenamento server-side do front ainda exigem implementação.

Consulte `docs/entrega/roteiro-s6.md` e `docs/entrega/evidencias-s6.md` antes de apresentar.
