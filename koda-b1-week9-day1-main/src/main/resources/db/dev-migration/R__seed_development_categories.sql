INSERT INTO categories (name) VALUES
('Electronics'), ('Fashion'), ('Furniture'), ('Office Supplies')
ON CONFLICT (name) DO NOTHING;