CREATE DATABASE IF NOT EXISTS mydb DEFAULT CHARACTER SET utf8mb4;
USE mydb;

CREATE TABLE IF NOT EXISTS tb_tutor (
  id_tutor INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL,
  endereco VARCHAR(150) NOT NULL,
  telefone VARCHAR(15) NOT NULL,
  email VARCHAR(100) NOT NULL,
  PRIMARY KEY (id_tutor)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS tb_veterinario (
  id_veterinario INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL,
  crmv VARCHAR(20) NOT NULL,
  especialidade VARCHAR(60) NOT NULL,
  telefone VARCHAR(15) NOT NULL,
  PRIMARY KEY (id_veterinario)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS tb_pet (
  id_pet INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(60) NOT NULL,
  especie VARCHAR(45) NOT NULL,
  raca VARCHAR(45) DEFAULT 'SRD',
  idade INT NOT NULL,
  id_tutor INT NOT NULL,
  PRIMARY KEY (id_pet),
  CONSTRAINT fk_pet_tutor
    FOREIGN KEY (id_tutor)
    REFERENCES tb_tutor (id_tutor)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS tb_atendimento (
  id_atendimento INT NOT NULL AUTO_INCREMENT,
  data DATETIME NOT NULL,
  descricao VARCHAR(255) NOT NULL,
  id_veterinario INT NOT NULL,
  id_pet INT NOT NULL,
  PRIMARY KEY (id_atendimento),
  CONSTRAINT fk_atendimento_veterinario
    FOREIGN KEY (id_veterinario)
    REFERENCES tb_veterinario (id_veterinario),
  CONSTRAINT fk_atendimento_pet
    FOREIGN KEY (id_pet)
    REFERENCES tb_pet (id_pet)
) ENGINE = InnoDB;

-- Tutor padrão para evitar erro de chave estrangeira ao cadastrar pets no Java.
-- O ID é fixo e o INSERT é idempotente: pode rodar o script várias vezes sem duplicar o tutor.
INSERT INTO tb_tutor (id_tutor, nome, endereco, telefone, email)
VALUES (1, 'Tutor Balcão', 'Rua da Clínica, 10', '41999999999', 'contato@clinica.com')
ON DUPLICATE KEY UPDATE
  nome = VALUES(nome),
  endereco = VALUES(endereco),
  telefone = VALUES(telefone),
  email = VALUES(email);