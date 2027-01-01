
ALTER TABLE wallets ADD COLUMN is_system BOOLEAN NOT NULL DEFAULT FALSE;

ALTER TABLE wallets DROP CONSTRAINT wallets_balance_check;
ALTER TABLE wallets ADD CONSTRAINT wallets_balance_check CHECK (balance>=0 OR wallets.is_system);

CREATE UNIQUE INDEX one_system_wallet ON wallets (is_system) WHERE is_system;

ALTER TABLE transfers ADD COLUMN type VARCHAR(20) NOT NULL CHECK(type IN('DEPOSIT','TRANSFER'));

ALTER TABLE transfers ALTER COLUMN from_wallet_id SET NOT NULL;

INSERT INTO users(email, password_hash,role)
VALUES ('system@ledgerpay.internal','DISABLED','SYSTEM');

INSERT INTO wallets (user_id,is_system)
SELECT id,TRUE FROM users WHERE email ='system@ledgerpay.internal';

