ALTER TABLE users
    DROP INDEX username,
    DROP INDEX email;

ALTER TABLE users
    ADD COLUMN consumer_applications_id BIGINT NOT NULL;

ALTER TABLE users
    ADD CONSTRAINT fk_users_consumer_applications
    FOREIGN KEY (consumer_applications_id)
    REFERENCES consumer_applications(id);

-- Unicidade composta: username + client
ALTER TABLE users
    ADD CONSTRAINT uk_users_username_client
    UNIQUE (username, consumer_applications_id);

-- Unicidade composta: email + client
ALTER TABLE users   
    ADD CONSTRAINT uk_uers_email_client
    UNIQUE(email, consumer_applications_id);
