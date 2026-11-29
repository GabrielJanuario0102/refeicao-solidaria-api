# Sprint 4 — Doações e anúncios

**Período:** 26 a 28/11/2026  
**Gerência:** Jefferson Lima  
**Objetivo:** entregar a base REST de doações e uma interface demonstrativa de publicação e gestão de anúncios.

## Entregas organizadas

| Item | Responsável | Material preparado para revisão |
|---|---|---|
| REF-33 (Story) | Jefferson acompanha | Formulário e listagem demonstrativa de anúncios |
| REF-34 (Story) | Jefferson acompanha | Contrato REST, controlador e regras de criação/consulta |
| REF-35 (Story) | Jefferson acompanha | Estados e operações permitidas para doações |
| REF-36 | Gabriel | DTOs, DoacaoService, DoacaoController, tratamento de erros |
| REF-37 | Robson | Revisão JPA, consultas SQL e registro de conferência |
| REF-38 | Matheus | Casos de teste, roteiro HTTP e verificação isolada do serviço |
| REF-39 | Jefferson | Escopo, dependências, revisão e encaminhamentos |
| REF-40 | Nelson | Formulário, contexto de anúncios, armazenamento e rotas do doador |

## Planejamento e dependências

O backend parte do modelo da Sprint 3 (`Doacao`, `Solicitacao`, `Usuario` e repositórios JPA). O controlador não deve retornar diretamente as entidades porque a entidade de usuário possui dados que não pertencem à resposta de doações.

A interface depende do `AuthContext` da Sprint 2 e das rotas protegidas da Sprint 3. Seus registros ficam no `localStorage` por e-mail demonstrativo. A ligação HTTP entre o frontend e o backend fica fora do escopo desta sprint.

**Ordem sugerida para integrar:** REF-28 + REF-32 → REF-36 → REF-38/REF-37; em paralelo REF-31 → REF-40. Depois revisar as três Stories.

## Revisão do incremento

### Back-end

- Criação, listagem com filtros, consulta por ID, edição e cancelamento implementados no serviço/controlador.
- Regras de quantidade positiva, aceite, conservação e prazos concentradas no serviço.
- Status inicial definido no backend, independentemente do cliente.
- Cancelamento de solicitações associadas realizado dentro da transação.

### Front-end

- Formulário dividido em três etapas, com validação e mensagem de confirmação.
- Listagem com edição e cancelamento de anúncios disponíveis.
- Persistência local segregada por conta demonstrativa, com aviso explícito sobre ausência de API.

### Banco e testes

- Relatório JPA e SQL de inspeção entregues com a REF-37.
- Cenários de validação do serviço e do módulo local entregues com a REF-38; resultados efetivos constam do relatório de testes.
- A execução de PostgreSQL, requisições HTTP reais, builds completos e revisão em Pull Request dependem do ambiente integrado da equipe.

## Riscos conhecidos

1. O identificador do doador ainda é fornecido pelo cliente na API. Até existir autenticação/autorização real, o endpoint não deve ser publicado.
2. O cancelamento é registrado na entidade `Solicitacao` quando há solicitações, mas não há coluna de auditoria do motivo na entidade `Doacao`.
3. As publicações do navegador não aparecem no banco PostgreSQL.
4. O merge pode exigir conciliação de `App.tsx`, `Sidebar.tsx` e `routes/index.tsx` se houver alterações paralelas.

## Decisões de escopo

A Sprint 4 trata a criação de anúncios e suas regras principais. Solicitações por instituições, reservas efetivas, coleta/entrega e sincronização entre frontend/API serão tratadas nos incrementos seguintes. Não apresentar o modo demonstrativo como uma funcionalidade integrada de produção.

## Registro de encerramento técnico

Os artefatos relativos às oito issues foram organizados e documentados para entrega à equipe. A verificação isolada da REF-38 registrou 20/20 casos do serviço e 21/21 casos das regras do frontend, além de análise sintática das telas TS/TSX. A aprovação das Stories no Jira deve considerar as evidências reais dos testes e as revisões das branches; nenhum PR ou aceite remoto foi atribuído sem comprovação.
