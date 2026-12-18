-- Correction d'un defaut de la sauvegarde (constate apres la restauration)
--
-- Probleme : la fonction stock.inventory_in_stock lit les tables "rental" et
-- "inventory" sans indiquer leur schema. Comme la fonction appartient au schema
-- stock, MySQL cherche stock.rental, qui n'existe pas (rental est dans boutique) :
--   ERROR 1146 (42S02): Table 'stock.rental' doesn't exist
-- Les procedures film_in_stock et film_not_in_stock appellent cette fonction :
-- elles echouent donc aussi.
--
-- Correction : prefixer les tables par leur schema (boutique.rental, stock.inventory).

DROP FUNCTION IF EXISTS stock.inventory_in_stock;

DELIMITER $$
CREATE FUNCTION stock.inventory_in_stock(p_inventory_id INT) RETURNS BOOLEAN
READS SQL DATA
BEGIN
    DECLARE v_rentals INT;
    DECLARE v_out     INT;

    -- Un exemplaire est en stock s'il n'a aucune location,
    -- ou si toutes ses locations ont une date de retour.
    SELECT COUNT(*) INTO v_rentals
    FROM boutique.rental
    WHERE inventory_id = p_inventory_id;

    IF v_rentals = 0 THEN
      RETURN TRUE;
    END IF;

    SELECT COUNT(r.rental_id) INTO v_out
    FROM stock.inventory i
    LEFT JOIN boutique.rental r ON r.inventory_id = i.inventory_id
    WHERE i.inventory_id = p_inventory_id
      AND r.return_date IS NULL;

    IF v_out > 0 THEN
      RETURN FALSE;
    ELSE
      RETURN TRUE;
    END IF;
END $$
DELIMITER ;

-- Tests : la fonction et les procedures doivent maintenant repondre
SELECT stock.inventory_in_stock(1) AS en_stock;
CALL stock.film_in_stock(1, 1, @nb);
CALL stock.film_not_in_stock(1, 1, @nb2);
