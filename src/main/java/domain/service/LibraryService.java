package domain.service;

import domain.model.LibraryItem;
import domain.model.Loan;
import domain.model.Reader;

import java.util.*;

public interface LibraryService {

    void addBook(LibraryItem book);
    void removeBook(long id);
    LibraryItem findBook(long id);
    List<LibraryItem> getAllBooks();

    void addReader(Reader reader);
    void removeReader(long id);
    Reader findReader(long id);
    List<Reader> getAllReaders();

    void issueBook(long bookId, long readerId);
    void returnBook(long bookId, long readerId);
    List<Loan> getHistory();

    List<LibraryItem> getBooksByAuthorSortedByYear(String author);
    Map<String, Long> getBookCountByGenre(String genre);
    double getAverageYear();
    List<LibraryItem> getTopNBooks(int n, boolean oldest);
    Optional<Reader> getMostActiveReader();
    boolean hasUnreturnedBooks(long readerId);
    Map<String, Long> getReportByAuthor();
}
