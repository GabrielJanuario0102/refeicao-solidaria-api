# REF-47 — Testes da API de solicitações

## Execução isolada do serviço

**Resultado:** **36/36 verificações aprovadas**. Foram compilados o serviço, o controlador, os DTOs e os modelos Java 21 com dublês locais das APIs Spring/JPA. Os testes foram executados em memória, sem subir o Spring Boot. Saída integral em `verificacao_isolada/RESULTADO_EXECUCAO_API.txt`.

| Cenário | Casos | Resultado |
|---|---|---|
| Criação de solicitação, identificação e data | T01–T03 | Aprovado |
| Listagem, filtros e busca por ID | T04–T10 | Aprovado |
| Quantidade, perfil, IDs inválidos e duplicidade | T11–T16 | Aprovado |
| Aprovação e consistência de saldo/status | T17–T25 | Aprovado |
| Recusa e cancelamento com controles de titularidade | T26–T33 | Aprovado |
| Consulta final de pedidos aprovados | T34 | Aprovado |
| Doação vencida e prazo de retirada expirado | T35–T36 | Aprovado |

### O que os testes cobriram

- Criação sempre em estado `PENDENTE`.
- Rejeição para quantidades nulas, negativas ou maiores que o saldo.
- Confirmação de perfil `INSTITUICAO` para solicitar e dono do anúncio para aprovar/recusar.
- Desconto do saldo na aprovação, estado parcialmente reservado e totalmente reservado.
- Bloqueio de aprovação duplicada e de solicitações para doação esgotada.
- Cancelamento apenas de pedido pendente, pelo solicitante, com justificativa.

### Testes HTTP

O roteiro `api-solicitacoes.http` foi incluído com exemplos de requisição para a API. **Não foi executado contra um servidor HTTP**: não há evidências de status `201`, `200` ou `409` recebidos de um Spring Boot em execução. Os resultados acima são específicos da lógica Java isolada. O controlador apenas foi compilado com dublês do framework.

### Reproduzir

No Windows, a partir da pasta do pacote:

```powershell
python .\verificacao_isolada\executar.py C:\caminho\refeicao-solidaria-api
```

É necessário integrar as Sprints 2, 3, 4 e 5 na cópia da API e ter JDK 21 instalado. Para validar HTTP, execute a aplicação e use `api-solicitacoes.http` com registros existentes no banco.
