package mk.ukim.finki.wp.emtlab1.model.exception;
public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super("Book with id " + id + " not found");
    }
}
