CREATE TABLE estabelecimento (
    id BIGSERIAL PRIMARY KEY,
    cnpj VARCHAR(18) UNIQUE,
    nome_fantasia VARCHAR(150) NOT NULL,
    email_login VARCHAR(150) UNIQUE NOT NULL,
    senha_hash VARCHAR(255) NOT NULL,
    chave_pix VARCHAR(150),
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE cliente (
    id BIGSERIAL PRIMARY KEY,
    estabelecimento_id BIGINT NOT NULL REFERENCES estabelecimento(id),
    nome_cliente VARCHAR(150) NOT NULL,
    telefone_cliente VARCHAR(30) NOT NULL,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    cpf_cliente VARCHAR(14),
    limite_credito NUMERIC(10, 2),
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE INDEX idx_cliente_estabelecimento ON cliente(estabelecimento_id);