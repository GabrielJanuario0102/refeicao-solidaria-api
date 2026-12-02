# REF-54 — Infraestrutura, banco e persistência

## Inicialização

Pré-requisito: Docker Desktop em execução. Em `refeicao-solidaria-api`:

```powershell
docker compose up -d
docker compose ps
docker compose exec db pg_isready -U postgres -d refeicaosolidaria
docker compose exec db psql -U postgres -d refeicaosolidaria -c "\dt"
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```

O pgAdmin está em `http://localhost:5051`, e-mail padrão `admin@local.dev`, senha `admin`; para conectar por dentro do pgAdmin, host `db` e porta `5432`. A API executada na máquina usa `localhost:5444`.

## Conferência do mapeamento

Entidades: `usuarios`, `doacoes` e `solicitacoes` (nomes conforme `@Table`); FKs de doação para doador e de solicitação para instituição e doação. Os enums JPA são armazenados como texto por `@Enumerated(EnumType.STRING)`; os tipos `Long` são consistentes nos repositórios. Conferir também as restrições de quantidade positiva via regras da API.

Execute `docs/banco/auditoria-s6.sql` em uma base **de desenvolvimento** para inspecionar saldos e solicitações. Ela é somente leitura.

## Resultado da inspeção dos arquivos

- Compose: serviço `db` Postgres 15 Alpine, porta `5444:5432`, volume nomeado e healthcheck; serviço `pgadmin` depende de `service_healthy`.
- Datasource: URL, usuário e senha por variáveis de ambiente, com padrões locais; Hibernate em `update` apenas para desenvolvimento.
- A API é persistente via JPA, mas telas web continuam com sessão, anúncios e pedidos locais; não há sincronização entre os dois conjuntos.

## Resultado do ambiente

**Inspeção estática:** configuração conferida quanto a nomes, portas, banco e sintaxe. **Não executado neste ambiente:** Docker Engine, migração real de esquema, SQL no PostgreSQL, teste de conexão da API ou navegador. Esses passos são de homologação presencial da equipe; não se devem inventar logs.
