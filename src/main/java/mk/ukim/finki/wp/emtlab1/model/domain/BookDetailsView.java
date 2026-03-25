package mk.ukim.finki.wp.emtlab1.model.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Getter
@NoArgsConstructor
@Table(name = "v_book_details")
public class BookDetailsView {

    @Id
    private Long id;

    private String name;

    private String category;

    private String state;

    private Integer availableCopies;

    private String authorFullName;

    private String countryName;
}