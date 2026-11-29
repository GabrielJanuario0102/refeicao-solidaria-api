# Verificação das regras de anúncios — REF-38 / REF-40

**Escopo:** validação de `regrasDoacao.ts` (módulo demonstrativo do frontend) compilado com TypeScript em modo estrito e executado com Node 22.

| Caso | Condição | Resultado observado | Status |
|---|---|---|---|
| F01 | dados válidos | Conforme ao comportamento esperado | Passou |
| F02 | nome vazio | Conforme ao comportamento esperado | Passou |
| F03 | nome longo | Conforme ao comportamento esperado | Passou |
| F04 | quantidade zero | Conforme ao comportamento esperado | Passou |
| F05 | quantidade fracionada | Conforme ao comportamento esperado | Passou |
| F06 | sem conservação | Conforme ao comportamento esperado | Passou |
| F07 | sem endereço | Conforme ao comportamento esperado | Passou |
| F08 | sem declaração | Conforme ao comportamento esperado | Passou |
| F09 | validade vencida | Conforme ao comportamento esperado | Passou |
| F10 | retirada vencida | Conforme ao comportamento esperado | Passou |
| F11 | retirada após validade | Conforme ao comportamento esperado | Passou |
| F12 | preparo depois da validade | Conforme ao comportamento esperado | Passou |
| F13 | criação disponível | Conforme ao comportamento esperado | Passou |
| F14 | normalização de e-mail | Conforme ao comportamento esperado | Passou |
| F15 | edição mantém id e situação | Conforme ao comportamento esperado | Passou |
| F16 | cancelamento registra motivo | Conforme ao comportamento esperado | Passou |
| F17 | cancelamento exige motivo | Conforme ao comportamento esperado | Passou |
| F18 | edição bloqueada após cancelamento | Conforme ao comportamento esperado | Passou |
| F19 | cancelamento bloqueado após conclusão | Conforme ao comportamento esperado | Passou |
| F20 | leitura de JSON inválido | Conforme ao comportamento esperado | Passou |
| F21 | leitura de anúncios válidos | Conforme ao comportamento esperado | Passou |

**Resultado:** 21 verificações automatizadas, 21 aprovadas. O arquivo `verificacao_isolada/RESULTADO_EXECUCAO_FRONT.txt` contém a saída da execução.

**Não coberto:** integração com `AuthContext`, navegação por `BrowserRouter`, componentes React renderizados e persistência real do `localStorage` em navegador. Esses pontos exigem a aplicação em execução.
