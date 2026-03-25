CREATE MATERIALIZED VIEW mv_book_category_stats AS
SELECT
    b.category                                      AS category,
    COUNT(b.id)                                     AS total_books,
    COALESCE(SUM(b.available_copies), 0)            AS total_available_copies,
    COUNT(CASE WHEN b.state <> 'GOOD' THEN 1 END)  AS books_not_in_good_state
FROM books b
WHERE b.deleted = false
GROUP BY b.category;