-- Consulta somente leitura. Execute depois que o Spring gerar as tabelas.
SELECT table_name FROM information_schema.tables
 WHERE table_schema = 'public' AND table_name IN ('usuarios','doacoes','solicitacoes') ORDER BY table_name;
SELECT d.id AS id_doacao, d.nome_alimento, d.status, d.quantidade_disponivel,
       COUNT(s.id) AS total_solicitacoes,
       COALESCE(SUM(CASE WHEN s.status='APROVADA' THEN s.quantidade_solicitada ELSE 0 END),0) AS quantidade_reservada
FROM doacoes d LEFT JOIN solicitacoes s ON s.id_doacao=d.id
GROUP BY d.id, d.nome_alimento, d.status, d.quantidade_disponivel ORDER BY d.id;
SELECT s.id, s.status, s.quantidade_solicitada, s.id_instituicao, s.id_doacao,
       d.nome_alimento FROM solicitacoes s JOIN doacoes d ON s.id_doacao=d.id ORDER BY s.id;
