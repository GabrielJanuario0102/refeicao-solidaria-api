# Reproduzir a validação isolada e builds — REF-55

No pacote do responsável (`05_NELSON_REF-55`), a pasta `verificacao_isolada` contém os executores, os casos de teste e as saídas de referência. Mantenha `verificacao_isolada` fora de `src` e ajuste os caminhos conforme o clone local.

## 1. Validação isolada da API (Java 21)

No Windows PowerShell, com JDK 21+ no `PATH` (por exemplo, JDK 25 com `--release 21`) e Python 3:

```powershell
$env:PATH = "C:\Program Files\Java\jdk-25.0.2\bin;" + $env:PATH
python .\verificacao_isolada\executar_api.py C:\caminho\refeicao-solidaria-api
```

**Limitação:** o script compila os arquivos com `javac --release 21` e verifica métodos de `DoacaoService` e `SolicitacaoService` contra stubs JPA/Spring em memória, sem subir o Spring Boot nem conectar ao PostgreSQL.

## 2. Regras de frontend e build Vite (`refeicao-solidaria-web`)

O pacote `verificacao_isolada/*.cjs` foi gerado originalmente com a API CJS do TypeScript 5.8.3. Como `refeicao-solidaria-web` utiliza TypeScript `7.0.2` (cujo pacote não expõe `ts.transpileModule` / `ts.createSourceFile` no mesmo formato CJS), utilize os comandos nativos do projeto e do Node.js v24+:

```powershell
cd C:\caminho\refeicao-solidaria-web
npm.cmd install
npm.cmd run build
```

- `npm.cmd run build` executa `tsc -b && vite build`, validando tipagem e sintaxe de todos os arquivos `.ts`/`.tsx` e gerando o bundle de produção em `dist/`.
- Com Node.js v24+, os módulos `src/contexts/regrasAdmin.ts` e `src/contexts/regrasTransportes.ts` também podem ser importados diretamente via suporte nativo a TypeScript para executar as 24 verificações de regras sem transpilação externa.
- Caso deseje executar exatamente os scripts legados `testar_regras_front.cjs` e `verificar_sintaxe.cjs` no Windows, utilize um diretório auxiliar com TypeScript 5.8.x instalado (`npm install --save-dev typescript@5.8.3`).

## 3. Validação integrada com PostgreSQL e API Spring Boot

Com o **Docker Desktop em execução**:

```powershell
cd C:\caminho\refeicao-solidaria-api
docker compose up -d
docker compose ps
docker compose exec db pg_isready -U postgres -d refeicaosolidaria
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```

Após a API subir na porta `8080`, execute as requisições de `docs/testes/api-doacoes.http` e `docs/testes/api-solicitacoes.http` e consulte `docs/banco/auditoria-s6.sql` no banco de desenvolvimento.
