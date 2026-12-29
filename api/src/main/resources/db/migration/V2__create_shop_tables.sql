CREATE TABLE users (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    full_name text NOT NULL,
    email text NOT NULL UNIQUE CHECK (email = lower(email)),
    password_hash text NOT NULL,
    role text NOT NULL CHECK (role = 'OWNER'),
    created_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE products (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    category_id bigint NOT NULL REFERENCES categories (id),
    name  varchar(40) NOT NULL,
    slug text NOT NULL UNIQUE,
    description varchar(60) NOT NULL,
    price_cents integer NOT NULL CHECK (price_cents > 0),
    image_url text,
    stock_quantity integer NOT NULL DEFAULT 0 CHECK (stock_quantity >= 0),
    low_stock_threshold integer NOT NULL DEFAULT 5 CHECK (low_stock_threshold >= 0),
    active boolean NOT NULL DEFAULT true,
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE orders (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    -- 4 characters, never O, 0, I or 1
    reference text NOT NULL UNIQUE CHECK (reference ~ '^[A-HJ-NP-Z2-9]{4}$'),
    checkout_key uuid NOT NULL UNIQUE,
    customer_name  text NOT NULL,
    customer_phone text NOT NULL,
    status text NOT NULL DEFAULT 'PENDING'
        CHECK (status IN ('PENDING', 'READY', 'COLLECTED', 'CANCELLED')),
    total_cents integer NOT NULL CHECK (total_cents > 0),
    created_at timestamptz NOT NULL DEFAULT now(),
    updated_at timestamptz NOT NULL DEFAULT now(),
    collected_at timestamptz,
    -- collected_at is filled in exactly when the order is collected
    CHECK ((status = 'COLLECTED') = (collected_at IS NOT NULL))
);

CREATE TABLE order_items (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    order_id bigint NOT NULL REFERENCES orders (id),
    product_id bigint NOT NULL REFERENCES products (id),
    product_name varchar(40) NOT NULL,
    unit_price_cents integer NOT NULL CHECK (unit_price_cents > 0),
    quantity integer NOT NULL CHECK (quantity > 0)
);

CREATE TABLE stock_movements (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    product_id bigint NOT NULL REFERENCES products (id),
    order_id bigint REFERENCES orders (id),
    user_id bigint REFERENCES users (id),
    type text NOT NULL,
    quantity_change integer NOT NULL,
    note text,
    created_at timestamptz NOT NULL DEFAULT now(),
    -- each type only allows its own direction
    CHECK (
     (type IN ('RESTOCK', 'RETURN') AND quantity_change > 0)
         OR (type = 'SALE' AND quantity_change < 0)
         OR (type = 'ADJUSTMENT' AND quantity_change <> 0)
     ),
    -- sales and returns belong to an order, the others never do
    CHECK ((type IN ('SALE', 'RETURN')) = (order_id IS NOT NULL))
);

-- PostgreSQL does not index foreign keys by itself
CREATE INDEX ON products (category_id);
CREATE INDEX ON order_items (order_id);
CREATE INDEX ON order_items (product_id);
CREATE INDEX ON stock_movements (product_id);
CREATE INDEX ON stock_movements (order_id);