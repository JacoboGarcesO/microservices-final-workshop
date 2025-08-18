CREATE TABLE IF NOT EXISTS accounts (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   number VARCHAR(30) NOT NULL UNIQUE,
   type VARCHAR(10) NOT NULL,
   bank_id BIGINT NOT NULL,
   holder_name VARCHAR(50) NOT NULL,
   balance DECIMAL(18,2) DEFAULT 0.00,
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO accounts (number, type, bank_id, holder_name, balance) VALUES
('0000000001', 'SAVINGS', 1, 'Juan Perez', 1000.00),
('0000000002', 'SAVINGS', 1, 'Pedro Perez', 1000.00),
('0000000003', 'SAVINGS', 2, 'Maria Perez', 2000.00);