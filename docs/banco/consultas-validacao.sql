-- Consultas de conferência para a base local de desenvolvimento.
-- Nenhum comando altera dados.

SELECT table_name
FROM information_schema.tables
WHERE table_schema = 'public'
  AND table_name IN ('usuarios', 'doacoes', 'solicitacoes')
ORDER BY table_name;

SELECT table_name, column_name, data_type, is_nullable
FROM information_schema.columns
WHERE table_schema = 'public'
  AND table_name IN ('doacoes', 'solicitacoes')
ORDER BY table_name, ordinal_position;

SELECT conrelid::regclass AS tabela, conname AS restricao,
       pg_get_constraintdef(oid) AS definicao
FROM pg_constraint
WHERE conrelid IN ('doacoes'::regclass, 'solicitacoes'::regclass)
ORDER BY tabela, restricao;

SELECT status, COUNT(*) AS quantidade
FROM doacoes
GROUP BY status
ORDER BY status;

SELECT id_doador, status, COUNT(*) AS total
FROM doacoes
GROUP BY id_doador, status
ORDER BY id_doador, status;

SELECT d.id, d.nome_alimento, d.status, s.id AS solicitacao,
       s.status AS status_solicitacao, s.motivo_cancelamento
FROM doacoes d
LEFT JOIN solicitacoes s ON s.id_doacao = d.id
ORDER BY d.id, s.id;
