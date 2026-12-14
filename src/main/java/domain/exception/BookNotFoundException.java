package domain.exception;

public class BookNotFoundException extends RuntimeException {

    public BookNotFoundException(long id) {
        super("The book with Id " + id + " was not found.");
    }
}
