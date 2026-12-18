-- I-2 : insertion d'un nouveau film dans stock.film
INSERT INTO stock.film
  (title, description, release_year, language_id, rental_duration,
   rental_rate, length, replacement_cost, rating, special_features)
VALUES
  ('LE GRIOT DE THIES', 'Un documentaire sur la vie a Thies', 2026, 1,
   3, 4.99, 90, 19.99, 'PG', 'Trailers,Behind the Scenes');

-- Verification (I-3) : le film doit apparaitre dans film, film_text et film_list
SELECT film_id, title FROM stock.film      WHERE title = 'LE GRIOT DE THIES';
SELECT film_id, title FROM stock.film_text WHERE title = 'LE GRIOT DE THIES';
SELECT FID, title     FROM stock.film_list WHERE title = 'LE GRIOT DE THIES';
