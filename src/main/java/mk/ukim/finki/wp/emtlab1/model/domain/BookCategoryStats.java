package mk.ukim.finki.wp.emtlab1.model.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Getter
@NoArgsConstructor
@Table(name = "mv_book_category_stats")
public class BookCategoryStats {

    @Id
    private String category;

    private Long totalBooks;

    private Long totalAvailableCopies;

    private Long booksNotInGoodState;
}