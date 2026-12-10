CREATE TABLE refresh_token(
    id bigserial PRIMARY KEY ,
    user_id bigint NOT NULL REFERENCES app_user(id) ON DELETE CASCADE ,
    token_hash VARCHAR(64) NOT NULL UNIQUE ,
    expires_at timestamptz NOT NULL ,
    revoked_at timestamptz ,
    created_at timestamptz NOT NULL DEFAULT now()
);

CREATE INDEX idx_refresh_token_user_id ON refresh_token(user_id);