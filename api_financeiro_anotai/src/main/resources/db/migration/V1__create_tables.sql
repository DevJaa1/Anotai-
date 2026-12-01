CREATE TABLE conta_fiado (
    id BIGSERIAL PRIMARY KEY,
    estabelecimento_id BIGINT NOT NULL,
    cliente_id BIGINT NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    valor_original NUMERIC(10, 2) NOT NULL,
    saldo_devedor NUMERIC(10, 2) NOT NULL,
    data_compra DATE NOT NULL,
    data_prevista_pagamento DATE NOT NULL,
    status VARCHAR(20) NOT NULL
);

CREATE TABLE pagamento (
    id BIGSERIAL PRIMARY KEY,
    estabelecimento_id BIGINT NOT NULL,
    conta_fiado_id BIGINT NOT NULL REFERENCES conta_fiado(id),
    valor_pago NUMERIC(10, 2) NOT NULL,
    forma_pagamento VARCHAR(30) NOT NULL,
    data_pagamento TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_conta_estabelecimento ON conta_fiado(estabelecimento_id);
CREATE INDEX idx_conta_cliente ON conta_fiado(cliente_id);
CREATE INDEX idx_pagamento_estabelecimento ON pagamento(estabelecimento_id);