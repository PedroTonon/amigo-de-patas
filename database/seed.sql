-- Amigo de Patas | Dados fictícios para demonstração local
-- Execute schema.sql antes deste arquivo.
-- Use exclusivamente em uma base de desenvolvimento vazia.
-- Não apaga dados nem modifica registros existentes.
-- Os CPFs abaixo são identificadores fictícios (não são CPFs válidos).
-- As fotos ficam vazias para não depender de imagens externas.

USE sistema_adocao;

START TRANSACTION;

-- Proteção contra a reinserção de exemplos em uma base já preenchida.
SET @base_vazia = (
    (SELECT COUNT(*) FROM ANIMAL) = 0
    AND (SELECT COUNT(*) FROM ADOTANTE) = 0
    AND (SELECT COUNT(*) FROM ADOCAO) = 0
);

INSERT INTO ANIMAL
    (id_animal, nome, especie, sexo, idade, porte, descricao, status)
SELECT id_animal, nome, especie, sexo, idade, porte, descricao, status
FROM (
    SELECT 1 AS id_animal, 'Luna' AS nome, 'Cachorro' AS especie,
           'Femea' AS sexo, 2 AS idade, 'Medio' AS porte,
           'Carinhosa e brincalhona, gosta de passeios e companhia.' AS descricao,
           'DISPONIVEL' AS status
    UNION ALL SELECT 2, 'Thor', 'Cachorro', 'Macho', 3, 'Grande',
           'Companheiro dócil e cheio de energia.', 'DISPONIVEL'
    UNION ALL SELECT 3, 'Mel', 'Cachorro', 'Femea', 1, 'Pequeno',
           'Curiosa e afetuosa, adora brincar.', 'DISPONIVEL'
    UNION ALL SELECT 4, 'Mingau', 'Gato', 'Macho', 2, 'Pequeno',
           'Tranquilo e sociável, gosta de descansar perto das pessoas.', 'DISPONIVEL'
    UNION ALL SELECT 5, 'Nina', 'Gato', 'Femea', 1, 'Pequeno',
           'Brincalhona e curiosa, espera um lar acolhedor.', 'DISPONIVEL'
    UNION ALL SELECT 6, 'Bob', 'Cachorro', 'Macho', 5, 'Medio',
           'Calmo e companheiro, aprecia momentos de descanso.', 'DISPONIVEL'
    UNION ALL SELECT 7, 'Amora', 'Gato', 'Femea', 3, 'Pequeno',
           'Gatinha afetuosa, já encontrou um lar.', 'ADOTADO'
    UNION ALL SELECT 8, 'Max', 'Cachorro', 'Macho', 4, 'Grande',
           'Amigável e leal, já foi adotado.', 'ADOTADO'
    UNION ALL SELECT 9, 'Pipoca', 'Gato', 'Femea', 2, 'Pequeno',
           'Curiosa e carinhosa, já encontrou uma família.', 'ADOTADO'
) AS exemplos
WHERE @base_vazia = 1;

INSERT INTO ADOTANTE (id_adotante, nome, cpf)
SELECT id_adotante, nome, cpf
FROM (
    SELECT 1 AS id_adotante, 'Alex Souza' AS nome, '00000000001' AS cpf
    UNION ALL SELECT 2, 'Marina Lima', '00000000002'
) AS exemplos
WHERE @base_vazia = 1;

INSERT INTO ADOCAO (id_adocao, id_animal, id_adotante, data_adocao)
SELECT id_adocao, id_animal, id_adotante, data_adocao
FROM (
    SELECT 1 AS id_adocao, 7 AS id_animal, 1 AS id_adotante,
           CAST('2026-11-10' AS DATE) AS data_adocao
    UNION ALL SELECT 2, 8, 2, CAST('2026-11-15' AS DATE)
    UNION ALL SELECT 3, 9, 1, CAST('2026-11-20' AS DATE)
) AS exemplos
WHERE @base_vazia = 1;

COMMIT;

SELECT IF(
    @base_vazia = 1,
    'Dados fictícios inseridos.',
    'Base não vazia: nenhuma alteração realizada.'
) AS resultado;
