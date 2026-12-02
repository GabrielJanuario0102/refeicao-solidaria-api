# REF-41 — Como instituição, quero procurar ofertas e solicitar alimentos

**Tipo:** Story  
**Sprint:** 5 (29/11 a 01/12/2026)  
**Acompanhamento:** Nelson Nunes  
**Entregas associadas:** REF-44 (web), REF-45 (API), REF-46 (banco), REF-47 (testes), REF-48 (gestão).

## Descrição

O catálogo apresenta anúncios publicados no mesmo navegador, com nome, endereço, quantidade disponível e prazo. A instituição informa a quantidade, cria um pedido pendente e acompanha seu estado em Minhas solicitações.

## Critérios de aceite

Acesso restrito ao perfil INSTITUICAO; não mostrar anúncios cancelados ou vencidos; quantidade inteira e positiva, limitada ao saldo calculado; impedir pedido pendente duplicado da mesma instituição para a mesma doação; atualizar listagem após o envio.

## Revisão técnica registrada

Lógica local coberta por testes T01-T11/T29-T30 da REF-47. Navegação real e persistência no navegador não foram exercitadas nesta validação.

## Comentário para o Jira

A implementação correspondente foi preparada nas REFs 44 e 45. Os testes isolados da REF-47 registraram 36 cenários Java aprovados e 30 cenários TypeScript aprovados. A conclusão da Story e sua apresentação dependem de revisão e integração reais das branches do projeto.
