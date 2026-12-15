-- CREATE DATABASE koda_store;
-- CREATE DATABASE koda_store_test;
-- ALTER USER postgres WITH PASSWORD 'postgres';
-- DROP DATABASE koda_store;
SELECT p.id, p.name AS product_name,
    c.id AS category_id, c.name AS category_name
FROM products AS p
LEFT JOIN categories AS c
    ON p.category_id = c.id
ORDER BY p.id;