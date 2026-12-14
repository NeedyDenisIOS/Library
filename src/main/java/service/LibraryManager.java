package service;

import model.Book;
import model.LibraryItem;
import model.Loan;
import model.Reader;

import java.util.*;

public class LibraryManager {

    private final Map<Integer, LibraryItem> books = new HashMap<>();
    private final Map<Integer, Reader> readers = new HashMap<>();
    private final List<Loan> history = new ArrayList<>();

    public void addBook(LibraryItem book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("A book with this ID already exists!");
        }
        books.put(book.getId(), book);
    }

    public void removeBook(int id) {
        if (!books.containsKey(id)) {
            throw new IllegalArgumentException("There is no book with that ID in the library.");
        }
        books.remove(id);
    }

    public LibraryItem findBookById(int id) {
        return books.get(id);
    }

    public Collection<LibraryItem> getAllBooks() {
        return books.values();
    }

    public void addReader(Reader reader) {
        if (readers.containsKey(reader.getId())) {
            throw new IllegalArgumentException("A user with this ID already exists.");
        }
    }

    public void removeReader(int id) {
        if (!readers.containsKey(id)) {
            throw new IllegalArgumentException("There is no reader with that ID in the library.");
        }
    }

    public Reader findReaderById(int id) {
        return readers.get(id);
    }

    public Collection<Reader> getAllReaders() {
        return readers.values();
    }

    public void issueBook(int bookId, int readerId) {
        LibraryItem book = findBookById(bookId);
        Reader reader = findReaderById(readerId);

        if (book == null) {
            throw new IllegalArgumentException("The book was not found.");
        }
        if (reader == null) {
            throw new IllegalArgumentException("The reader was not found.");
        }

        for (Reader r : readers.values()) {
            if (r.getBorrowedBookId().contains(bookId)) {
                throw new IllegalArgumentException("The book has already been issued to another reader.");
            }
        }
        reader.borrowBook(bookId);

        Loan loan = new Loan(bookId, readerId, Loan.Action.BORROW);
        history.add(loan);
    }

    public void returnBook(int bookId, int readerId) {
        Reader reader = findReaderById(readerId);
        if (reader == null) {
            throw new IllegalArgumentException("The reader was not found.");
        }
        if (!reader.getBorrowedBookId().contains(bookId)) {
            throw new IllegalArgumentException("The book was not found.");
        }
        reader.returnBook(bookId);

        Loan loan = new Loan(bookId, readerId, Loan.Action.RETURN);
        history.add(loan);
    }

    public List<Loan> getHistory() {
        return history;
    }
}
