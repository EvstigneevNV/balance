CREATE TABLE IF NOT EXISTS balances (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(128) NOT NULL UNIQUE,
    value NUMERIC(20,4) NOT NULL CHECK (value >= 0)
);

CREATE TABLE IF NOT EXISTS transactions (
    id UUID PRIMARY KEY,
    balance_id BIGINT NOT NULL REFERENCES balances(id) ON DELETE CASCADE,
    type VARCHAR(16) NOT NULL,
    amount NUMERIC(20,4) NOT NULL CHECK (amount > 0),
    currency VARCHAR(8) NOT NULL,
    timestamp TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX IF NOT EXISTS idx_tx_balance_id ON transactions(balance_id);
