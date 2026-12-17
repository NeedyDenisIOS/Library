package domain.service;

import domain.model.LibraryItem;
import domain.model.Reader;
import domain.exception.ReaderNotFoundException;
import domain.repository.LibraryItemRepository;
import domain.repository.ReaderRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ReportServiceImpl implements ReportService{

    private final LibraryItemRepository libraryItemRepository;
    private final ReaderRepository readerRepository;

    public ReportServiceImpl(LibraryItemRepository libraryItemRepository, ReaderRepository readerRepository) {
        this.libraryItemRepository = libraryItemRepository;
        this.readerRepository = readerRepository;
    }

    @Override
    public List<LibraryItem> getBooksByAuthorSortedByYear(String author) {
        return libraryItemRepository.findAll().stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .sorted(Comparator.comparingInt(LibraryItem::getYear))
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, Long> getBookCountByGenre(String genre) {
        return libraryItemRepository.findAll().stream()
                .collect(Collectors.groupingBy(LibraryItem::getGenre, Collectors.counting()));
    }

    @Override
    public double getAverageYear() {
        return libraryItemRepository.findAll().stream()
                .mapToInt(LibraryItem::getYear)
                .average()
                .orElse(0);
    }

    @Override
    public List<LibraryItem> getTopOldestOrNewestBooks(int limit, boolean ascending) {
        Comparator<LibraryItem> comparator = Comparator.comparingInt(LibraryItem::getYear);
        if (!ascending) {
            comparator = comparator.reversed();
        }

        return libraryItemRepository.findAll().stream()
                .sorted(comparator)
                .limit(limit)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Reader> getMostActiveReader() {
        return readerRepository.findAll().stream()
                .max(Comparator.comparingInt(r -> r.getBorrowedBookId().size()));
    }

    @Override
    public boolean hasUnreturnedBooks(long readerId) {
        Reader reader = readerRepository.findReaderById(readerId);
        if (reader == null) {
            throw new ReaderNotFoundException(readerId);
        }

        return !reader.getBorrowedBookId().isEmpty();
    }

    @Override
    public Map<String, Long> getReportByAuthor() {
        return libraryItemRepository.findAll().stream()
                .collect(Collectors.groupingBy(LibraryItem::getAuthor, Collectors.counting()));
    }
}
