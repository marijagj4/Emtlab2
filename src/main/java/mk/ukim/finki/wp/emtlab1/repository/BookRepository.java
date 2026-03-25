package mk.ukim.finki.wp.emtlab1.repository;

import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookCategory;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.emtlab1.model.projection.BookDetailsProjection;
import mk.ukim.finki.wp.emtlab1.model.projection.BookSummaryProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("""
        SELECT b.id AS id,
               b.name AS name,
               b.category AS category,
               b.state AS state,
               b.availableCopies AS availableCopies
        FROM Book b
        WHERE (:category IS NULL OR b.category = :category)
          AND (:state IS NULL OR b.state = :state)
          AND (:authorId IS NULL OR b.author.id = :authorId)
          AND (:availableOnly = false OR b.availableCopies > 0)
    """)
    Page<BookSummaryProjection> findAllFiltered(
            @Param("category") BookCategory category,
            @Param("state") BookState state,
            @Param("authorId") Long authorId,
            @Param("availableOnly") boolean availableOnly,
            Pageable pageable
    );

    @EntityGraph(attributePaths = {"author", "author.country"})
    @Query("SELECT b FROM Book b WHERE b.id = :id")
    Optional<Book> findByIdWithAuthorAndCountry(@Param("id") Long id);

    @Query("""
        SELECT b.id AS id,
               b.name AS name,
               b.category AS category,
               b.state AS state,
               b.availableCopies AS availableCopies,
               a.name AS authorName,
               a.surname AS authorSurname,
               c.name AS authorCountry
        FROM Book b
        JOIN b.author a
        JOIN a.country c
        WHERE b.id = :id
    """)
    Optional<BookDetailsProjection> findDetailsById(@Param("id") Long id);
    List<Book> findTop10ByOrderByRentCountDesc();
}