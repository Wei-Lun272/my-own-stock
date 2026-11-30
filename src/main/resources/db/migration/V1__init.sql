-- 儲藏區（冰箱、收納櫃等）
CREATE TABLE storage(
    id bigserial PRIMARY KEY,
    name varchar(64) not null ,
    created_at timestamptz NOT NULL DEFAULT now()
);

-- 分類
CREATE TABLE category(
    id bigserial primary key ,
    name varchar(16) unique not null ,
    created_at timestamptz NOT NULL DEFAULT now()
);

-- 品項
CREATE TABLE item(
    id bigserial primary key,
    storage_id bigint NOT NULL REFERENCES storage(id),
    name varchar(64) not null ,
    category_id bigint NOT NULL REFERENCES category(id),
    quantity numeric(10,2) NOT NULL CHECK (quantity >= 0),
    unit varchar(20) not null ,
    expiry_date date,
--     警戒數量可不填
    alert_quantity numeric(10,2) CHECK (alert_quantity >= 0),
    version integer NOT NULL DEFAULT 0 ,
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now()
);

-- 標籤，先暫時不加分類，有需要再加回來
CREATE TABLE tag(
    id bigserial primary key ,
    name varchar(32) not null unique ,
    created_at timestamptz NOT NULL DEFAULT now()
);

-- 物件＿標籤中間表，多對多關係
CREATE TABLE item_tag(
    item_id bigint not null REFERENCES item(id) ON DELETE CASCADE ,
    tag_id bigint not null REFERENCES tag(id) ON DELETE CASCADE ,
    primary key (item_id, tag_id)
);

-- 建立所需索引

-- 查特定儲藏區的物品
CREATE INDEX idx_item_storage_id ON item(storage_id);

-- 查即將到期的物品
CREATE INDEX idx_item_expiry_date ON item(expiry_date) WHERE expiry_date IS NOT NULL;

-- 查特定標籤物品
CREATE INDEX idx_item_tag_tag_id ON item_tag(tag_id);

-- 依分類篩選物品；刪除分類時檢查是否仍有物品使用
CREATE INDEX idx_item_category_id ON item(category_id);

