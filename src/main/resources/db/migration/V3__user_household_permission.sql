CREATE TABLE app_user(
    id bigserial PRIMARY KEY ,
    username varchar(16) NOT NULL UNIQUE ,
    password_hash text NOT NULL,
    created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE household(
    id bigserial PRIMARY KEY ,
    name varchar(32) NOT NULL ,
    created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE household_member(
    household_id bigint REFERENCES household(id) ON DELETE CASCADE ,
    user_id bigint REFERENCES app_user(id)  ON DELETE CASCADE,
    role varchar(8) NOT NULL CHECK ( role IN ('MANAGE','MEMBER') ),
    created_at timestamptz NOT NULL DEFAULT now(),
    PRIMARY KEY (household_id, user_id)
);

ALTER TABLE storage
    ADD COLUMN household_id bigint NOT NULL REFERENCES household(id),
    ADD COLUMN location varchar(64),
    ADD COLUMN shared boolean NOT NULL DEFAULT TRUE,
    ADD COLUMN created_by bigint NOT NULL REFERENCES app_user(id);

CREATE TABLE storage_permission(
    storage_id bigint REFERENCES storage(id)  ON DELETE CASCADE,
    user_id bigint REFERENCES app_user(id)  ON DELETE CASCADE,
    level VARCHAR(8) NOT NULL CHECK ( level IN ('MANAGE', 'MEMBER') ),
    created_at timestamptz NOT NULL DEFAULT now(),
    primary key (storage_id, user_id)
);

-- 列出某個家的所有儲藏區
CREATE INDEX idx_storage_household_id ON storage(household_id);
-- 列出直接授權給某個使用者的儲藏區
CREATE INDEX idx_storage_permission_user_id_storage_id ON storage_permission(user_id, storage_id);
-- 列出某個使用者是哪些家的成員
CREATE INDEX idx_household_member_user_id ON household_member(user_id);
