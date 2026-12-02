-- Script DDL - Plataforma DoaUniforme (MySQL)
CREATE DATABASE IF NOT EXISTS doa_uniforme CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE doa_uniforme;

CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    telefone VARCHAR(30),
    perfil VARCHAR(30) NOT NULL DEFAULT 'USUARIO'
);

CREATE TABLE pontos_coleta (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    endereco VARCHAR(255) NOT NULL,
    horario_funcionamento VARCHAR(120),
    escola_referencia VARCHAR(150)
);

CREATE TABLE uniformes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tipo VARCHAR(80) NOT NULL,
    tamanho VARCHAR(20) NOT NULL,
    escola VARCHAR(150) NOT NULL,
    estado_conservacao VARCHAR(50) NOT NULL,
    descricao VARCHAR(500),
    status VARCHAR(30) NOT NULL DEFAULT 'DISPONIVEL',
    doador_id BIGINT,
    ponto_coleta_id BIGINT,
    CONSTRAINT fk_uniforme_doador FOREIGN KEY (doador_id) REFERENCES usuarios(id),
    CONSTRAINT fk_uniforme_ponto FOREIGN KEY (ponto_coleta_id) REFERENCES pontos_coleta(id)
);

CREATE TABLE solicitacoes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    uniforme_id BIGINT NOT NULL,
    interessado_id BIGINT,
    nome_interessado VARCHAR(150),
    contato_interessado VARCHAR(120),
    mensagem VARCHAR(400),
    data_solicitacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_solicitacao_uniforme FOREIGN KEY (uniforme_id) REFERENCES uniformes(id),
    CONSTRAINT fk_solicitacao_usuario FOREIGN KEY (interessado_id) REFERENCES usuarios(id)
);
