CREATE TABLE tb_user (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         email VARCHAR(200) NOT NULL,
                         password VARCHAR(129) NOT NULL,
                         name VARCHAR(120),
                         PRIMARY KEY (id),
                         CONSTRAINT uk_user_email UNIQUE (email)
);

CREATE TABLE tb_user_external_project (
                                          id VARCHAR(200) NOT NULL,
                                          user_id BIGINT NOT NULL,
                                          name VARCHAR(120) NOT NULL,
                                          PRIMARY KEY (id, user_id),
                                          CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES tb_user(id)
);