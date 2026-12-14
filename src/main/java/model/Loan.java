package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Loan {

    public enum Action {BORROW, RETURN};

    private final int bookId;
    private final int readerId;
    private final Action action;
    private final LocalDateTime timestamp;

    public Loan (int bookId, int readerId, Action action) {
        this.bookId = bookId;
        this.readerId = readerId;
        this.action = action;
        this.timestamp = LocalDateTime.now();
    }

    public Loan(int bookId, int readerId, Action action, LocalDateTime timestamp) {
        this.bookId = bookId;
        this.readerId = readerId;
        this.action = action;
        this.timestamp = timestamp;
    }

    public int getBookId() {
        return bookId;
    }

    public int getReaderId() {
        return readerId;
    }

    public Action getAction() {
        return action;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return String.format("bookId: %d, readerId: %d, action: %s, timestamp: %s",
                getBookId(), getReaderId(), getAction(), getTimestamp().format(formatter));
    }
}
