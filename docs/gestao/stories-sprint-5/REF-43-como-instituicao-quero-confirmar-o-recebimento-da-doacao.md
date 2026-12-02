# REF-43 — Como instituição, quero confirmar o recebimento da doação

**Tipo:** Story  
**Sprint:** 5 (29/11 a 01/12/2026)  
**Acompanhamento:** Nelson Nunes  
**Entregas associadas:** REF-44 (web), REF-45 (API), REF-46 (banco), REF-47 (testes), REF-48 (gestão).

## Descrição

Após a aprovação, a instituição encontra seu pedido em Confirmar recebimento e registra a entrega como RECEBIDA no armazenamento local do protótipo.

## Critérios de aceite

Somente a própria instituição pode confirmar; o pedido precisa estar APROVADA; confirmação repetida deve ser rejeitada; pedido permanece no histórico local em estado RECEBIDA.

## Revisão técnica registrada

Regras cobertas pelos testes do módulo TypeScript da REF-47. O servidor não persiste confirmação de recebimento nesta Sprint; as telas não estão conectadas à API.

## Comentário para o Jira

A implementação correspondente foi preparada nas REFs 44 e 45. Os testes isolados da REF-47 registraram 36 cenários Java aprovados e 30 cenários TypeScript aprovados. A conclusão da Story e sua apresentação dependem de revisão e integração reais das branches do projeto.
