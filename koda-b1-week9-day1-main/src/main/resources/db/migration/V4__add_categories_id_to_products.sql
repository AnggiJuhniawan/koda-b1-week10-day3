ALTER TABLE products ADD COLUMN category_id BIGINT;
ALTER TABLE products ADD CONSTRAINT fk_products_categories
    FOREIGN KEY(category_id)
    REFERENCES categories (id)
    ON DELETE RESTRICT;

CREATE INDEX idx_products_category_id
    ON products (category_id);