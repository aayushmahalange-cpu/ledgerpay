
CREATE TABLE users(
    id BIGINT     GENERATED ALWAYS AS IDENTITY PRIMARY KEY ,
    email         VARCHAR(255) NOT NULL UNIQUE ,
    password_hash VARCHAR(255) NOT NULL ,
    role          VARCHAR(20) NOT NULL DEFAULT 'USER',
    created_at    TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE wallets (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id    BIGINT      NOT NULL UNIQUE REFERENCES users(id),
    balance    BIGINT      NOT NULL DEFAULT 0 CHECK (balance >= 0),
    version    BIGINT      NOT NULL DEFAULT 0,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE transfers (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    from_wallet_id  BIGINT      REFERENCES wallets(id), -- NULL for deposits
    to_wallet_id    BIGINT      NOT NULL REFERENCES wallets(id),
    amount          BIGINT      NOT NULL CHECK (amount > 0),
    status          VARCHAR(20) NOT NULL,
    idempotency_key VARCHAR(100),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    CHECK (from_wallet_id <> to_wallet_id),
    UNIQUE (from_wallet_id, idempotency_key)
);

CREATE TABLE ledger_entries (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    wallet_id   BIGINT      NOT NULL REFERENCES wallets(id),
    transfer_id BIGINT      NOT NULL REFERENCES transfers(id),
    type        VARCHAR(10) NOT NULL CHECK (type IN ('DEBIT', 'CREDIT')),
    amount      BIGINT      NOT NULL CHECK (amount > 0),
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX idx_ledger_wallet ON ledger_entries(wallet_id);
CREATE INDEX idx_transfers_to_wallet ON transfers(to_wallet_id);