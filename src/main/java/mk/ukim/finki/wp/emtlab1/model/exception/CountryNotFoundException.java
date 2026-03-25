package mk.ukim.finki.wp.emtlab1.model.exception;

public class CountryNotFoundException extends RuntimeException{
    public CountryNotFoundException(Long id){
        super("A country with id %d does not exists.".formatted(id));
    }
}
