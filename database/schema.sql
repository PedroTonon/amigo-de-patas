-- Amigo de Patas | Estrutura do banco de dados
-- Compatível com MySQL. Não contém dados pessoais nem credenciais.

CREATE DATABASE IF NOT EXISTS sistema_adocao
    DEFAULT CHARACTER SET utf8mb4;

USE sistema_adocao;

CREATE TABLE IF NOT EXISTS ANIMAL (
    id_animal INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    especie VARCHAR(50) NOT NULL,
    sexo VARCHAR(20) NOT NULL,
    idade INT NOT NULL,
    porte VARCHAR(20) NOT NULL,
    descricao TEXT,
    foto VARCHAR(255),
    status VARCHAR(20) NOT NULL DEFAULT 'DISPONIVEL'
);

CREATE TABLE IF NOT EXISTS ADOTANTE (
    id_adotante INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf CHAR(11) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS ADOCAO (
    id_adocao INT AUTO_INCREMENT PRIMARY KEY,
    id_animal INT NOT NULL UNIQUE,
    id_adotante INT NOT NULL,
    data_adocao DATE NOT NULL,

    CONSTRAINT fk_adocao_animal
        FOREIGN KEY (id_animal)
        REFERENCES ANIMAL(id_animal)
        ON UPDATE CASCADE
        ON DELETE RESTRICT,

    CONSTRAINT fk_adocao_adotante
        FOREIGN KEY (id_adotante)
        REFERENCES ADOTANTE(id_adotante)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);
