-- Criação do Banco de Dados
CREATE DATABASE IF NOT EXISTS sistema_escolar;
USE sistema_escolar;

-- Criação da tabela para armazenar os alunos e suas notas
CREATE TABLE IF NOT EXISTS alunos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    nota1 DOUBLE NOT NULL,
    nota2 DOUBLE NOT NULL,
    media DOUBLE NOT NULL,
    status VARCHAR(20) NOT NULL,
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Exemplo de inserção para teste
INSERT INTO alunos (nome, nota1, nota2, media, status) 
VALUES ('Lucas Abizethe', 10.0, 10.0, 10.0, 'APROVADO');

-- Comando para listar os cadastros
SELECT * FROM alunos;