package domain.exception;

public class BookAlreadyIssuedException extends RuntimeException {

    public BookAlreadyIssuedException(long id) {
        super("The book has already been issued to another reader.");
    }
}
