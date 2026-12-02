# REF-42 — Como doador, quero analisar solicitações recebidas

**Tipo:** Story  
**Sprint:** 5 (29/11 a 01/12/2026)  
**Acompanhamento:** Nelson Nunes  
**Entregas associadas:** REF-44 (web), REF-45 (API), REF-46 (banco), REF-47 (testes), REF-48 (gestão).

## Descrição

O doador visualiza os pedidos associados aos seus anúncios e escolhe aprovar ou recusar os pedidos pendentes. A aprovação reserva porções e reduz o saldo apresentado no fluxo local; o backend contém a mesma regra de desconto, com bloqueio transacional.

## Critérios de aceite

Apenas o titular do anúncio decide no modelo de regras; somente pedidos pendentes podem ser decididos; aprovação deve respeitar saldo; recusa não consome saldo; impedir repetição da decisão.

## Revisão técnica registrada

Regras cobertas pelos testes da REF-47: aprovação, recusa, saldo parcial/esgotado e titularidade. A API HTTP e o fluxo completo em navegador não foram exercitados.

## Comentário para o Jira

A implementação correspondente foi preparada nas REFs 44 e 45. Os testes isolados da REF-47 registraram 36 cenários Java aprovados e 30 cenários TypeScript aprovados. A conclusão da Story e sua apresentação dependem de revisão e integração reais das branches do projeto.
