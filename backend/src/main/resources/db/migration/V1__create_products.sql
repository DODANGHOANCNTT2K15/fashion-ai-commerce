CREATE TABLE products (
    id UUID PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    price NUMERIC(12, 2) NOT NULL,
    CONSTRAINT products_price_nonnegative CHECK (price >= 0)
);
