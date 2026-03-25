package mk.ukim.finki.wp.emtlab1.model.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookCategory;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookState;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "books")
public class Book extends BaseAuditableEntity {

    private String name;

    @Enumerated(EnumType.STRING)
    private BookCategory category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Author author;

    @Enumerated(EnumType.STRING)
    private BookState state;

    private Integer availableCopies;

    @Column(nullable = false)
    private Integer rentCount = 0; // 👈 ова нека биде НА КРАЈ
}