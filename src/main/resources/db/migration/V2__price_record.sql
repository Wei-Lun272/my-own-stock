CREATE TABLE price_record(
    id bigserial primary key ,
    item_id bigint REFERENCES item(id) NOT NULL ,
    price numeric(10,2) NOT NULL CHECK ( price >=0 ),
    quantity numeric(10,2) NOT NULL CHECK ( quantity > 0 ),
    purchased_at date NOT NULL DEFAULT current_date,
    store varchar(64),
    created_at timestamptz not null DEFAULT now()
);

CREATE INDEX idx_price_record_item_id ON price_record(item_id);