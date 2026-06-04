CREATE DATABASE IF NOT EXISTS order_db;

USE order_db;

CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_id VARCHAR(255),
    product_code VARCHAR(255),
    quantity INT,
    price DECIMAL(38,2),
    status VARCHAR(50)
);
