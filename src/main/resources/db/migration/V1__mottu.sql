CREATE TABLE mecanico (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE cliente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL
);

CREATE TABLE moto (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    modelo VARCHAR(255) NOT NULL,
    marca VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL,
    problema VARCHAR(255),
    mecanico_id BIGINT,
    ano INT NOT NULL,
    preco_por_dia DECIMAL(10,2) NOT NULL,
    CONSTRAINT fk_moto_mecanico FOREIGN KEY (mecanico_id) REFERENCES mecanico(id)
);

CREATE TABLE aluguel (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    moto_id BIGINT NOT NULL,
    data_inicio DATE NOT NULL,
    data_fim DATE NOT NULL,
    CONSTRAINT fk_aluguel_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(id),
    CONSTRAINT fk_aluguel_moto FOREIGN KEY (moto_id) REFERENCES moto(id)
);

INSERT INTO mecanico (nome, email) VALUES ('Carlos Silva', 'carlos@mottu.com');
INSERT INTO mecanico (nome, email) VALUES ('Fernanda Souza', 'fernanda@mottu.com');
INSERT INTO mecanico (nome, email) VALUES ('Ricardo Lima', 'ricardo@mottu.com');
INSERT INTO mecanico (nome, email) VALUES ('Juliana Rocha', 'juliana@mottu.com');
INSERT INTO mecanico (nome, email) VALUES ('Paulo Oliveira', 'paulo@mottu.com');

INSERT INTO cliente (nome, email) VALUES ('Ana Costa', 'ana.costa@email.com');
INSERT INTO cliente (nome, email) VALUES ('Bruno Martins', 'bruno.martins@email.com');
INSERT INTO cliente (nome, email) VALUES ('Clara Alves', 'clara.alves@email.com');
INSERT INTO cliente (nome, email) VALUES ('Diego Fernandes', 'diego.fernandes@email.com');
INSERT INTO cliente (nome, email) VALUES ('Mariana Souza', 'mariana.souza@email.com');
INSERT INTO moto (modelo, marca, status, problema, mecanico_id, ano, preco_por_dia)
VALUES ('CG 160', 'Honda', 'DISPONIVEL', NULL, 1, 2020, 50.00);

INSERT INTO moto (modelo, marca, status, problema, mecanico_id, ano, preco_por_dia)
VALUES ('Fazer 250', 'Yamaha', 'MANUTENCAO', 'Freio gasto', 2, 2019, 60.00);

INSERT INTO moto (modelo, marca, status, problema, mecanico_id, ano, preco_por_dia)
VALUES ('Ninja 400', 'Kawasaki', 'DISPONIVEL', NULL, 3, 2021, 120.00);

INSERT INTO moto (modelo, marca, status, problema, mecanico_id, ano, preco_por_dia)
VALUES ('Biz 125', 'Honda', 'ALUGADA', NULL, 4, 2018, 40.00);

INSERT INTO moto (modelo, marca, status, problema, mecanico_id, ano, preco_por_dia)
VALUES ('XRE 300', 'Honda', 'DISPONIVEL', 'Troca de óleo necessária', 5, 2022, 90.00);

INSERT INTO aluguel (cliente_id, moto_id, data_inicio, data_fim)
VALUES (1, 1, '2025-09-01', '2025-09-05');

INSERT INTO aluguel (cliente_id, moto_id, data_inicio, data_fim)
VALUES (2, 3, '2025-09-10', '2025-09-15');

INSERT INTO aluguel (cliente_id, moto_id, data_inicio, data_fim)
VALUES (3, 4, '2025-09-20', '2025-09-22');

INSERT INTO aluguel (cliente_id, moto_id, data_inicio, data_fim)
VALUES (4, 2, '2025-09-25', '2025-09-30');

INSERT INTO aluguel (cliente_id, moto_id, data_inicio, data_fim)
VALUES (5, 5, '2025-10-01', '2025-10-07');
