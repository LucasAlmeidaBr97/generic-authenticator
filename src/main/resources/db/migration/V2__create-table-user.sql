CREATE TABLE users (
    id BIGINT AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL,
    updated_at DATETIME,
    email_verified BOOLEAN NOT NULL DEFAULT TRUE,
    last_login_at DATETIME,
    user_status VARCHAR(50) NOT NULL,
    PRIMARY KEY (id)
);