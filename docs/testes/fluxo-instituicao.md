# REF-47 — Fluxo web: instituição, doador e recebimento

## Regras de solicitação

**Resultado:** **30/30 verificações aprovadas** com Node.js, executando o módulo `regrasSolicitacoes.ts` após transpilação TypeScript. **Análise de sintaxe:** 41 arquivos `.ts`/`.tsx` do projeto web montado localmente, sem erros de parser. As saídas foram anexadas em `verificacao_isolada`.

| Caso | Resultado observado |
|---|---|
| Pedido válido de instituição | Criado com estado `PENDENTE` |
| Quantidade zero, decimal ou maior que saldo | Rejeitada |
| Mesmo usuário cria pedido pendente repetido | Rejeitado |
| Anúncio cancelado, concluído ou vencido | Rejeitado |
| Instituição ou doador incorreto tenta aprovar | Rejeitado |
| Doador aprova 10 de 40 porções | Saldo calculado = 30 |
| Doador aprova as 30 restantes | Saldo calculado = 0 |
| Doador recusa | Pedido `RECUSADA`, sem desconto |
| Instituição cancela pendente com motivo | Pedido `CANCELADA` |
| Instituição confirma pedido aprovado | Pedido `RECEBIDA`, reserva mantida |
| Usuário ou estado incorreto na confirmação | Operação rejeitada |
| Dados locais inválidos | Leitura trata dados fora do formato |

### Navegação a conferir após integração

- Publicar doação com perfil `DOADOR` na Sprint 4.
- Entrar no mesmo navegador com `INSTITUICAO` e acessar o feed.
- Enviar solicitação; retornar à conta do doador original.
- Aprovar ou recusar; alternar para a instituição; confirmar o recebimento de um pedido aprovado.
- Repetir com quantidade acima do saldo e conferir a mensagem de erro.

**Execução em navegador:** não realizada. Os testes acima não comprovam cliques reais, redirecionamentos React Router, navegação em mobile ou salvamento entre sessões do navegador. A aplicação ainda utiliza `localStorage` e não chama a API REST.

### Reproduzir testes de regras

```powershell
node .\verificacao_isolada\teste_regras_front.cjs C:\caminho\refeicao-solidaria-web
```

O projeto web deve ter as dependências instaladas (`npm install`) para que o script carregue TypeScript.
