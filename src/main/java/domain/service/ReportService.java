package domain.service;

import domain.model.LibraryItem;
import domain.model.Reader;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ReportService {

    List<LibraryItem> getBooksByAuthorSortedByYear(String author);
    Map<String, Long> getBookCountByGenre(String genre);
    double getAverageYear();
    List<LibraryItem> getTopOldestOrNewestBooks(int limit, boolean ascending);
    Optional<Reader> getMostActiveReader();
    boolean hasUnreturnedBooks(long readerId);
    Map<String, Long> getReportByAuthor();
}
