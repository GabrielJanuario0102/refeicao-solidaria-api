# Roteiro de planning, review e retrospectiva — Sprint 4

**Gerente:** Jefferson Lima

## Planning — foco do incremento

Construir o fluxo inicial de doações sem antecipar a autenticação da API nem o gerenciamento completo de solicitações. A modelagem e os repositórios da Sprint 3 são a referência comum. A equipe deve trabalhar em branches por issue e unir as alterações por PR.

## Review — demonstração prevista

1. Criar uma doação com validade e retirada futuras pela API.
2. Consultar por ID e aplicar filtro `status=DISPONIVEL&idDoador=...`.
3. Tentar registrar uma doação vencida e observar o erro de regra de negócio.
4. Cancelar com justificativa e conferir status e solicitações associadas.
5. Entrar com perfil de doador na interface e publicar um anúncio local.
6. Atualizar o navegador, editar e cancelar um anúncio local.

## Retrospectiva — pontos para discussão

- **Funcionou bem:** divisão do backend, banco, testes e frontend sem sobreposição de responsabilidade.
- **Ponto de atenção:** a interface demonstrativa e a API ainda utilizam fontes de dados diferentes.
- **Melhoria seguinte:** criar contrato de autenticação, vincular identidade do doador à sessão do servidor e definir integração HTTP.

Estas observações servem como pauta e síntese técnica do incremento; não substituem ata de reunião nem presença dos integrantes.
