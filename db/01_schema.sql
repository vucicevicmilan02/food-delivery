-- 01_schema.sql
-- Pravi cetiri pocetne tabele za projekat dostave hrane.
-- Skripta moze da se pokrene vise puta: prvo brise tabele ako postoje.
-- Svaka tabela ima id tipa UUID. Ako ga ne navedes, baza ga sama napravi.

DROP TABLE IF EXISTS menu_items;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS customers;
DROP TABLE IF EXISTS restaurants;

-- Restoran koji prima narudzbine.
CREATE TABLE restaurants (
    id         UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name       VARCHAR(100) NOT NULL,
    address    VARCHAR(200) NOT NULL,
    phone      VARCHAR(30),
    is_open    BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);

-- Kategorija jelovnika jednog restorana (npr. "Pice", "Salate").
CREATE TABLE categories (
    id            UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    restaurant_id UUID        NOT NULL REFERENCES restaurants (id),
    name          VARCHAR(80) NOT NULL,
    display_order INT         NOT NULL DEFAULT 0,
    CONSTRAINT uq_categories_restaurant_name UNIQUE (restaurant_id, name)
);

-- Jelo u okviru jedne kategorije.
CREATE TABLE menu_items (
    id           UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    category_id  UUID           NOT NULL REFERENCES categories (id),
    name         VARCHAR(120)   NOT NULL,
    description  TEXT,
    price        NUMERIC(10, 2) NOT NULL,
    is_available BOOLEAN        NOT NULL DEFAULT TRUE,
    CONSTRAINT ck_menu_items_price_positive CHECK (price > 0)
);

-- Kupac koji narucuje hranu.
CREATE TABLE customers (
    id        UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    full_name VARCHAR(120) NOT NULL,
    email     VARCHAR(160) NOT NULL,
    phone     VARCHAR(30),
    address   VARCHAR(200) NOT NULL,
    CONSTRAINT uq_customers_email UNIQUE (email)
);
