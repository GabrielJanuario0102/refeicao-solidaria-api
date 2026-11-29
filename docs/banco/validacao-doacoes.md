# Conferência do banco — REF-37

**Escopo:** revisão da estrutura JPA, consultas derivadas e regras de persistência das doações.

## Resultado da revisão do código

| Item | Resultado | Observação |
|---|---|---|
| Chaves de `Usuario`, `Doacao` e `Solicitacao` | Conforme | Identificadores `Long` na implementação das Sprints 2 e 3 |
| Relacionamento doador → doação | Conforme | Associação `@ManyToOne`, FK `id_doador` não nula |
| Relacionamento solicitação → doação | Conforme | Associação `@ManyToOne`, FK `id_doacao` não nula |
| Persistência do status | Conforme | Enum `STRING` evita gravação por índice numérico |
| Consulta conjunta doador + status | Conforme no repositório | Método derivado existente na REF-32 |
| Cancelamento de solicitações abertas | Conferido no serviço | Transação atualiza `PENDENTE` e `APROVADA` |
| Inspeção real de tabelas PostgreSQL | Não executada neste pacote | Executar `consultas-validacao.sql` com o container local |

## Evidência de regras do serviço

A verificação isolada da REF-38 concluiu **20/20 cenários**, incluindo os filtros por status/doador e o cancelamento das solicitações abertas. Foi utilizada uma implementação em memória dos repositórios; isso **não** prova a execução de SQL no PostgreSQL. Consulte o relatório `docs/testes/api-doacoes.md`.

## Como repetir no ambiente do projeto

1. Subir o banco: `docker compose up -d db`.
2. Iniciar a API com `./mvnw spring-boot:run` (Windows: `mvnw.cmd`).
3. Abrir o `psql`: `docker compose exec db psql -U postgres -d refeicaosolidaria`.
4. Executar `docs/banco/consultas-validacao.sql` no `psql` ou pgAdmin.
5. Comparar chaves estrangeiras, colunas e contadores com os mapeamentos.

**Registro:** a revisão dos arquivos e a compilação isolada não comprovam que as tabelas já foram criadas na instância PostgreSQL da equipe. Nenhuma contagem de registros foi suposta.
