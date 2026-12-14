package domain.exception;

public class ReaderWithIdAlreadyExistsException extends RuntimeException {

    public ReaderWithIdAlreadyExistsException(long id) {
        super("A user with this ID " + id + " already exists.");
    }
}
