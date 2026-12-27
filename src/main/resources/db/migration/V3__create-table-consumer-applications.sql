CREATE TABLE consumer_applications (
    id BIGINT AUTO_INCREMENT,
    client_name VARCHAR(100) NOT NULL UNIQUE,
    name VARCHAR(255) NOT NULL UNIQUE,
    description VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    client_status VARCHAR(50) NOT NULL,
    PRIMARY KEY (id)
);