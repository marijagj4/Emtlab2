package mk.ukim.finki.wp.emtlab1.listeners;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mk.ukim.finki.wp.emtlab1.events.BookRentedEvent;
import mk.ukim.finki.wp.emtlab1.events.BookUnavailableEvent;
import mk.ukim.finki.wp.emtlab1.model.domain.ActivityLog;
import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import mk.ukim.finki.wp.emtlab1.repository.ActivityLogRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@AllArgsConstructor
public class BookEventListener {

    private final ActivityLogRepository activityLogRepository;

    @EventListener
    public void onBookRented(BookRentedEvent event) {
        Book book = event.getBook();
        log.info("Book rented: '{}', available copies left: {}",
                book.getName(), book.getAvailableCopies());
        activityLogRepository.save(new ActivityLog(book.getName(), "BOOK_RENTED"));
    }

    @EventListener
    public void onBookUnavailable(BookUnavailableEvent event) {
        Book book = event.getBook();
        log.warn("Book '{}' is now UNAVAILABLE (0 copies left)", book.getName());
        activityLogRepository.save(new ActivityLog(book.getName(), "BOOK_UNAVAILABLE"));
    }
}