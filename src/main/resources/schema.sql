/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  Raffael Beltrão
 * Created: 8 de jul. de 2026
 */

-- Remove as tabelas na ordem correta (filhas primeiro) para não violar chaves estrangeiras
DROP TABLE IF EXISTS item_receituario;
DROP TABLE IF EXISTS receituario;
DROP TABLE IF EXISTS prontuario;
DROP TABLE IF EXISTS consulta;
DROP TABLE IF EXISTS medicamento;
DROP TABLE IF EXISTS medico;
DROP TABLE IF EXISTS paciente;

-- Criação da tabela paciente
CREATE TABLE paciente (
    cpf VARCHAR(11) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    endereco VARCHAR(255),
    contato VARCHAR(50),
    plano_saude VARCHAR(100)
);

-- Criação da tabela medico
CREATE TABLE medico (
    crm VARCHAR(20) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    especialidade VARCHAR(100),
    contato VARCHAR(50),
    login VARCHAR(50),
    senha VARCHAR(50)
);

-- Criação da tabela medicamento
CREATE TABLE medicamento (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    dosagem_padrao VARCHAR(100)
);

-- Criação da tabela consulta
CREATE TABLE consulta (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    paciente_cpf VARCHAR(11),
    medico_crm VARCHAR(20),
    data_hora DATETIME NOT NULL,
    data_hora_volta DATETIME,
    observacao TEXT,
    realizada BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (paciente_cpf) REFERENCES paciente(cpf),
    FOREIGN KEY (medico_crm) REFERENCES medico(crm)
);

-- Criação da tabela prontuario
CREATE TABLE prontuario (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    consulta_codigo INT NOT NULL,
    descricao TEXT NOT NULL,
    observacao TEXT,
    FOREIGN KEY (consulta_codigo) REFERENCES consulta(codigo)
);

-- ADICIONADO: Tabela que o seu Java chama para guardar a receita vinculada ao prontuário
CREATE TABLE receituario (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    prontuario_codigo INT NOT NULL,
    observacao VARCHAR(255),
    FOREIGN KEY (prontuario_codigo) REFERENCES prontuario(codigo)
);

-- ADICIONADO: Tabela que guarda cada um dos medicamentos colocados na mesma receita
CREATE TABLE item_receituario (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    receituario_codigo INT NOT NULL,
    medicamento_codigo INT NOT NULL,
    dosagem INT,
    intervalo_entre_doses INT,
    observacao VARCHAR(255),
    FOREIGN KEY (receituario_codigo) REFERENCES receituario(codigo),
    FOREIGN KEY (medicamento_codigo) REFERENCES medicamento(codigo)
);