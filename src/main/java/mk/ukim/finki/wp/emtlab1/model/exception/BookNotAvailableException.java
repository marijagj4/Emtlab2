package mk.ukim.finki.wp.emtlab1.model.exception;

public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException(Long id) {
        super("Book with id " + id + " is not available for renting");
    }
}