-- i-Wish seed data: avatars + catalog items. Safe to run more than once.
USE iwish;

INSERT IGNORE INTO avatar (avatar_id, name, image) VALUES
  (1, 'Gift', 'avatar-gift.png'),
  (2, 'Cat', 'avatar-cat.png'),
  (3, 'Fox', 'avatar-fox.png'),
  (4, 'Panda', 'avatar-panda.png'),
  (5, 'Rabbit', 'avatar-rabbit.png'),
  (6, 'Owl', 'avatar-owl.png'),
  (7, 'Penguin', 'avatar-penguin.png'),
  (8, 'Lion', 'avatar-lion.png');

INSERT INTO catalog_item (name, description, category, price, image)
SELECT s.name, s.description, s.category, s.price, s.image
FROM (VALUES
  ROW('Wireless headphones', 'Over-ear, noise cancelling', 'Electronics', 3200.00, 'gifts/headphones.png'),
  ROW('Mechanical keyboard', 'Compact layout, backlit', 'Electronics', 2400.00, 'gifts/keyboard.png'),
  ROW('E-book reader', '6-inch display', 'Electronics', 5500.00, 'gifts/book.png'),
  ROW('Instant camera', 'Prints small photos on the spot', 'Electronics', 4800.00, 'gifts/camera.png'),
  ROW('Leather backpack', 'Fits a 15-inch laptop', 'Fashion', 1850.00, 'gifts/backpack.png'),
  ROW('Classic wristwatch', 'Steel case, leather strap', 'Fashion', 2750.00, 'gifts/watch.png'),
  ROW('Coffee grinder', 'Manual, ceramic burr', 'Home', 950.00, 'gifts/coffee.png'),
  ROW('Desk lamp', 'Dimmable, warm and cold light', 'Home', 600.00, 'gifts/lamp.png'),
  ROW('Board game', '2 to 6 players', 'Games', 780.00, 'gifts/dice.png'),
  ROW('Watercolour set', '24 colours with brushes', 'Art', 450.00, 'gifts/palette.png')
) AS s (name, description, category, price, image)
WHERE NOT EXISTS (SELECT 1 FROM catalog_item c WHERE c.name = s.name);

-- Fill gift pictures for databases seeded before images were added.
UPDATE catalog_item
SET image = CASE name
  WHEN 'Wireless headphones' THEN 'gifts/headphones.png'
  WHEN 'Mechanical keyboard' THEN 'gifts/keyboard.png'
  WHEN 'E-book reader' THEN 'gifts/book.png'
  WHEN 'Instant camera' THEN 'gifts/camera.png'
  WHEN 'Leather backpack' THEN 'gifts/backpack.png'
  WHEN 'Classic wristwatch' THEN 'gifts/watch.png'
  WHEN 'Coffee grinder' THEN 'gifts/coffee.png'
  WHEN 'Desk lamp' THEN 'gifts/lamp.png'
  WHEN 'Board game' THEN 'gifts/dice.png'
  WHEN 'Watercolour set' THEN 'gifts/palette.png'
  ELSE image
END
WHERE image IS NULL
  AND name IN (
    'Wireless headphones', 'Mechanical keyboard', 'E-book reader', 'Instant camera',
    'Leather backpack', 'Classic wristwatch', 'Coffee grinder', 'Desk lamp',
    'Board game', 'Watercolour set'
  );
