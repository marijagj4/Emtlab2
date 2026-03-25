CREATE VIEW v_book_details AS
SELECT
    b.id                                AS id,
    b.name                              AS name,
    b.category                          AS category,
    b.state                             AS state,
    b.available_copies                  AS available_copies,
    CONCAT(a.name, ' ', a.surname)      AS author_full_name,
    c.name                              AS country_name
FROM books b
         JOIN authors a ON b.author_id = a.id
         JOIN countries c ON a.country_id = c.id
WHERE b.deleted = false;