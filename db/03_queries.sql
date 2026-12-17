-- 1. Svi otvoreni restorani, po imenu
SELECT id, name, address, phone
FROM restaurants
WHERE is_open
ORDER BY name;
-- 2. Sva jela jednog restorana sa nazivom kategorije
SELECT m.name,
       m.price,
       c.name AS kategorija
FROM menu_items m
JOIN categories c 
     ON m.category_id = c.id
JOIN restaurants r 
     ON c.restaurant_id = r.id
WHERE r.name = 'Kod Mike'
ORDER BY c.display_order, m.name;
--3. Broj jela po restoranu
SELECT r.name,
       r.id,
       COUNT(m.id) AS broj_jela
FROM restaurants r
LEFT JOIN categories c 
      ON r.id = c.restaurant_id
LEFT JOIN menu_items m 
      ON c.id = m.category_id
GROUP BY r.name, r.id;
-- 4. Najskuplje jelo u svakom restoranu
SELECT r.name AS restoran,
       m.name AS jelo,
       m.price
FROM restaurants r
JOIN categories c ON c.restaurant_id = r.id
JOIN menu_items m ON m.category_id = c.id
WHERE m.price = (
    SELECT MAX(m2.price)
    FROM menu_items m2
    JOIN categories c2 ON c2.id = m2.category_id
    WHERE c2.restaurant_id = r.id
)
ORDER BY r.name;

-- 5. Prosečna cena po kategoriji
SELECT r.name AS restoran,
       c.name AS kategorija,
       ROUND(AVG(m.price), 2) AS prosecna_cena
FROM menu_items m
JOIN categories c  ON m.category_id = c.id
JOIN restaurants r ON c.restaurant_id = r.id
GROUP BY r.name, c.id, c.name
ORDER BY r.name, c.name;

--6. Kupci bez upisanog telefona
SELECT  full_name,
        email
FROM customers
WHERE phone is NULL
ORDER BY full_name;

-- 7. Restorani koji nemaju nijedno jelo
SELECT r.name
FROM restaurants r
LEFT JOIN categories c ON c.restaurant_id = r.id
LEFT JOIN menu_items m ON m.category_id = c.id
GROUP BY r.id, r.name
HAVING COUNT(m.id) = 0
ORDER BY r.name;

--8, jela koja trenutno nisu dostupna, sa imenom restorana
SELECT  r.name AS restoran,
        m.name AS jelo,
        'nedostupno' AS status
FROM menu_items m
JOIN categories c ON m.category_id = c.id
JOIN restaurants r ON c.restaurant_id = r.id

WHERE m.is_available is FALSE
ORDER BY r.name, m.name;