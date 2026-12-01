-- Issue #6: same conversion as V8, for companies. Uses uuid_v7_from_ms (created in V8, dropped in V10).

-- Existing rows get base timestamp + old id, which keeps the original id order. The base sits in the past,
-- before any id the application generates (see V8).
ALTER TABLE tb_company ADD COLUMN uuid UUID;
UPDATE tb_company
SET uuid = uuid_v7_from_ms((extract(EPOCH FROM now() - INTERVAL '1 day') * 1000)::BIGINT
                               - (SELECT max(id) FROM tb_company) + id);
ALTER TABLE tb_company ALTER COLUMN uuid SET NOT NULL;

-- Carry the relationship over to the new key.
ALTER TABLE tb_contract ADD COLUMN client_company_uuid UUID;
UPDATE tb_contract c SET client_company_uuid = co.uuid FROM tb_company co WHERE c.client_company_id = co.id;

-- Dropping the columns also drops the old FK, PK and index, whatever names they got (baselined databases
-- were created by Hibernate).
ALTER TABLE tb_contract DROP COLUMN client_company_id;
ALTER TABLE tb_company DROP COLUMN id CASCADE;

ALTER TABLE tb_company RENAME COLUMN uuid TO id;
ALTER TABLE tb_company ADD CONSTRAINT tb_company_pkey PRIMARY KEY (id);

ALTER TABLE tb_contract RENAME COLUMN client_company_uuid TO client_company_id;
ALTER TABLE tb_contract ADD CONSTRAINT fk_contract_client_company FOREIGN KEY (client_company_id) REFERENCES tb_company (id);
CREATE INDEX idx_contract_client_company_id ON tb_contract (client_company_id);
