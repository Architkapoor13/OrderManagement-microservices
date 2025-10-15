-- Orders
INSERT INTO order_entity (order_status, price) VALUES
('PENDING', 4999.00),
('CONFIRMED', 12999.00),
('PROCESSING', 7999.00);

-- Order Items
INSERT INTO order_item_entity (product_id, quantity, order_id) VALUES
(1, 2, 1),
(2, 1, 1),
(3, 1, 2),
(4, 3, 2),
(5, 1, 3);
