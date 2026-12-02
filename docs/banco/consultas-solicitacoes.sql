-- REF-46: executar no banco refeicaosolidaria após criar os dados pela API.
SELECT s.id, s.status, s.quantidade_solicitada, s.id_instituicao,
       s.id_doacao, d.id_doador, d.quantidade_disponivel, d.status AS status_doacao
FROM solicitacoes s JOIN doacoes d ON d.id = s.id_doacao
ORDER BY s.id;

SELECT d.id, d.nome_alimento, d.quantidade_disponivel, d.status,
       COUNT(s.id) FILTER (WHERE s.status = 'PENDENTE') AS pendentes,
       COALESCE(SUM(s.quantidade_solicitada) FILTER (WHERE s.status = 'APROVADA'), 0) AS aprovadas
FROM doacoes d LEFT JOIN solicitacoes s ON s.id_doacao = d.id
GROUP BY d.id, d.nome_alimento, d.quantidade_disponivel, d.status
ORDER BY d.id;

SELECT id, nome_alimento, quantidade_disponivel, status
FROM doacoes WHERE quantidade_disponivel < 0;
