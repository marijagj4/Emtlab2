package mk.ukim.finki.wp.emtlab1.model.projection;

import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookCategory;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookState;

public interface BookSummaryProjection {
    Long getId();
    String getName();
    BookCategory getCategory();
    BookState getState();
    Integer getAvailableCopies();
}