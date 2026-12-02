USE mydb;

-- Remove tutores "Tutor Balcão" duplicados criados por execuções antigas do scheme.sql.
-- Antes de apagar, os pets desses tutores são apontados para o tutor padrão (ID 1).
UPDATE tb_pet p
JOIN tb_tutor t ON t.id_tutor = p.id_tutor
SET p.id_tutor = 1
WHERE t.id_tutor <> 1
  AND t.nome = 'Tutor Balcão';

DELETE FROM tb_tutor
WHERE id_tutor <> 1
  AND nome = 'Tutor Balcão';
