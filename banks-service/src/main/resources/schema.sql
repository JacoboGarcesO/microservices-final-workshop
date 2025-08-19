CREATE TABLE IF NOT EXISTS banks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    city VARCHAR(200) NOT NULL
);

INSERT INTO banks(name, city) VALUES ('Bancolombia', 'Medellin');
INSERT INTO banks(name, city) VALUES ('Banco de Bogota ', 'Bogota');
INSERT INTO banks(name, city) VALUES ('Banco Itau', 'Cali');
INSERT INTO banks(name, city) VALUES ('Banco Agrario', 'Tunja');
