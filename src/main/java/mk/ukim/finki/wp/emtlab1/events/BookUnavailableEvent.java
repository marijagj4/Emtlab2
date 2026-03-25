package mk.ukim.finki.wp.emtlab1.events;

import lombok.Getter;
import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import org.springframework.context.ApplicationEvent;

@Getter
public class BookUnavailableEvent extends ApplicationEvent {

    private final Book book;

    public BookUnavailableEvent(Object source, Book book) {
        super(source);
        this.book = book;
    }
}