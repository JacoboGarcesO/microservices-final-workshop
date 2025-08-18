CREATE TABLE IF NOT EXISTS banks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    code VARCHAR(50) UNIQUE,
    country VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO banks (name, code, country) VALUES ('Bancolombia', 'BCO', 'Colombia');
INSERT INTO banks (name, code, country) VALUES ('Davivienda', 'DAV', 'Colombia');