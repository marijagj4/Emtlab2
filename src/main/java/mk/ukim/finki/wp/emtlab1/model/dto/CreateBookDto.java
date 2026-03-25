package mk.ukim.finki.wp.emtlab1.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import mk.ukim.finki.wp.emtlab1.model.domain.Author;
import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookCategory;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookState;

public record CreateBookDto(
        @NotBlank(message = "A name is required.")
        String name,

        @NotNull
        BookCategory category,

        @NotNull
        Long authorId,

        @NotNull
        BookState state,

        @Min(value = 0)
        Integer availableCopies
) {

        public Book toBook(Author author) {
                Book book = new Book();
                book.setName(name);
                book.setCategory(category);
                book.setAuthor(author);
                book.setState(state);
                book.setAvailableCopies(availableCopies);
                return book;
        }
}