package domain.exception;

public class BookWithIdAlreadyExistsException extends RuntimeException {

    public BookWithIdAlreadyExistsException(long id) {
        super("The book with the ID " + id + " already exists.");
    }
}
