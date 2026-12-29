INSERT INTO categories (name, slug) VALUES
    ('Hot food', 'hot-food'),
    ('Sweet treats', 'sweet-treats'),
    ('Drinks', 'drinks'),
    ('Snacks', 'snacks');

INSERT INTO products (category_id, name, slug, description, price_cents, image_url, stock_quantity)
SELECT (SELECT c.id FROM categories c WHERE c.slug = v.category_slug),
       v.name, v.slug, v.description, v.price_cents, '/food/' || v.slug || '.webp', v.stock
FROM (VALUES
  ('hot-food', 'Hot Dog', 'hot-dog', 'Mustard and crisp lettuce', 3000, 12),
  ('hot-food', 'Chip Roll', 'chip-roll', 'Fresh chips, tomato sauce', 2500, 3),
  ('hot-food', 'Cheeseburger', 'cheeseburger', 'Beef, cheese, lettuce and tomato', 4500, 14),
  ('hot-food', 'Pizza Slice', 'pizza-slice', 'Pepperoni, cheese and basil', 2400, 9),
  ('hot-food', 'Cheese Toastie', 'cheese-toastie', 'Ham and melted cheese', 2200, 11),
  ('sweet-treats', 'Pink Doughnut', 'pink-doughnut', 'Iced, with sprinkles', 1800, 8),
  ('sweet-treats', 'Choc Doughnut', 'choc-doughnut', 'Dark icing, with sprinkles', 1800, 10),
  ('sweet-treats', 'Blueberry Muffin', 'blueberry-muffin', 'Baked this morning', 2000, 7),
  ('sweet-treats', 'Choc Chip Cookie', 'choc-chip-cookie', 'Big, with dark chocolate', 1200, 18),
  ('sweet-treats', 'Ice Lolly', 'ice-lolly', 'Berry, orange and pineapple', 1000, 15),
  ('drinks', 'Orange Soda', 'orange-soda', '330 ml, cold', 1600, 0),
  ('drinks', 'Still Water', 'still-water', '500 ml, cold', 1100, 24),
  ('drinks', 'Apple Juice', 'apple-juice', '250 ml, cold', 1500, 16),
  ('drinks', 'Iced Tea', 'iced-tea', 'Lemon and mint, 350 ml', 1700, 10),
  ('drinks', 'Hot Chocolate', 'hot-chocolate', 'Whipped cream, marshmallows', 2000, 12),
  ('snacks', 'Salted Chips', 'salted-chips', 'Crunchy, 45 g', 1400, 20),
  ('snacks', 'Chilli Chips', 'chilli-chips', 'Hot and crunchy, 45 g', 1400, 9),
  ('snacks', 'Popcorn', 'popcorn', 'Salted, 60 g', 1200, 15),
  ('snacks', 'Red Apple', 'red-apple', 'Crisp and sweet', 800, 20),
  ('snacks', 'Bananas', 'bananas', 'Two, ripe', 1000, 13)
) AS v (category_slug, name, slug, description, price_cents, stock);

-- The history has to explain the stock from the first day
INSERT INTO stock_movements (product_id, type, quantity_change, note)
SELECT id, 'RESTOCK', stock_quantity, 'Opening stock'
FROM products
WHERE stock_quantity > 0;