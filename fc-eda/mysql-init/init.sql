CREATE TABLE clients (
    id VARCHAR(255),
    name VARCHAR(255),
    email VARCHAR(255),
    created_at DATE
);

CREATE TABLE accounts (
    id VARCHAR(255),
    client_id VARCHAR(255),
    balance INT,
    created_at DATE
);

CREATE TABLE transactions (
    id VARCHAR(255),
    account_id_from VARCHAR(255),
    account_id_to VARCHAR(255),
    amount INT,
    created_at DATE
);

INSERT INTO clients (id, name, email, created_at) VALUES
(UUID(), 'Joe Doe', 'joe.doe@example.com', CURDATE()),
(UUID(), 'Jane Doe', 'jane.doe@example.com', CURDATE());

SET @joe_id = (SELECT id FROM clients WHERE name = 'Joe Doe');
SET @jane_id = (SELECT id FROM clients WHERE name = 'Jane Doe');

INSERT INTO accounts (id, client_id, balance, created_at) VALUES
('f549f186-9300-11f0-87e8-b608a349e02f', @joe_id, 1000, CURDATE()),
('f549f225-9300-11f0-87e8-b608a349e02f', @jane_id, 1500, CURDATE());