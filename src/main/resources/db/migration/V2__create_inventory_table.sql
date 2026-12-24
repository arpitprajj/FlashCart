CREATE TABLE inventory (

    id UUID PRIMARY KEY,

    product_id UUID NOT NULL UNIQUE,

    total_quantity INTEGER NOT NULL DEFAULT 0,

    available_quantity INTEGER NOT NULL DEFAULT 0,

    reserved_quantity INTEGER NOT NULL DEFAULT 0,

    sold_quantity INTEGER NOT NULL DEFAULT 0,

    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),

    CONSTRAINT fk_inventory_product
        FOREIGN KEY (product_id)
        REFERENCES products(id),

    CONSTRAINT chk_total_quantity
        CHECK (total_quantity >= 0),

    CONSTRAINT chk_available_quantity
        CHECK (available_quantity >= 0),

    CONSTRAINT chk_reserved_quantity
        CHECK (reserved_quantity >= 0),

    CONSTRAINT chk_sold_quantity
        CHECK (sold_quantity >= 0),

    CONSTRAINT chk_inventory_balance
        CHECK (
            total_quantity =
                available_quantity +
                reserved_quantity +
                sold_quantity
        )
);