CREATE TABLE estabelecimento (
    id BIGSERIAL PRIMARY KEY,
    nome_fantasia VARCHAR(150) NOT NULL,
    email_login VARCHAR(150) UNIQUE NOT NULL,
    senha_hash VARCHAR(255) NOT NULL,
    chave_pix VARCHAR(150),
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE cliente (
    id BIGSERIAL PRIMARY KEY,
    estabelecimento_id BIGINT NOT NULL REFERENCES estabelecimento(id),
    nome VARCHAR(150) NOT NULL,
    telefone VARCHAR(30) NOT NULL,
    observacao TEXT,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE conta_fiado (
    id BIGSERIAL PRIMARY KEY,
    estabelecimento_id BIGINT NOT NULL REFERENCES estabelecimento(id),
    cliente_id BIGINT NOT NULL REFERENCES cliente(id),
    descricao VARCHAR(255) NOT NULL,
    valor_original NUMERIC(10, 2) NOT NULL,
    saldo_devedor NUMERIC(10, 2) NOT NULL,
    data_compra DATE NOT NULL,
    data_prevista_pagamento DATE NOT NULL,
    status VARCHAR(20) NOT NULL
);

CREATE TABLE pagamento (
    id BIGSERIAL PRIMARY KEY,
    estabelecimento_id BIGINT NOT NULL REFERENCES estabelecimento(id),
    conta_fiado_id BIGINT NOT NULL REFERENCES conta_fiado(id),
    valor_pago NUMERIC(10, 2) NOT NULL,
    forma_pagamento VARCHAR(30) NOT NULL,
    data_pagamento TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_cliente_estabelecimento ON cliente(estabelecimento_id);
CREATE INDEX idx_conta_estabelecimento ON conta_fiado(estabelecimento_id);
CREATE INDEX idx_conta_cliente ON conta_fiado(cliente_id);
CREATE INDEX idx_pagamento_estabelecimento ON pagamento(estabelecimento_id);