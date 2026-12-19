-- Sample catalog (prices in EGP are placeholders). Safe to run twice: names already in the catalog are skipped.
USE iwish;
INSERT INTO catalog_item (name, description, category, price)
SELECT s.name, s.description, s.category, s.price
FROM (VALUES
  ROW('Wireless headphones', 'Over-ear, noise cancelling', 'Electronics', 3200.00),
  ROW('Mechanical keyboard', 'Compact layout, backlit', 'Electronics', 2400.00),
  ROW('E-book reader', '6-inch display', 'Electronics', 5500.00),
  ROW('Instant camera', 'Prints small photos on the spot', 'Electronics', 4800.00),
  ROW('Leather backpack', 'Fits a 15-inch laptop', 'Fashion', 1850.00),
  ROW('Classic wristwatch', 'Steel case, leather strap', 'Fashion', 2750.00),
  ROW('Coffee grinder', 'Manual, ceramic burr', 'Home', 950.00),
  ROW('Desk lamp', 'Dimmable, warm and cold light', 'Home', 600.00),
  ROW('Board game', '2 to 6 players', 'Games', 780.00),
  ROW('Watercolour set', '24 colours with brushes', 'Art', 450.00)
) AS s (name, description, category, price)
WHERE NOT EXISTS (SELECT 1 FROM catalog_item c WHERE c.name = s.name);
