package domain.exception;

public class ReaderNotFoundException extends RuntimeException {
    public ReaderNotFoundException(long id) {
        super("The reader with Id " + id + " was not found.");
    }
}
