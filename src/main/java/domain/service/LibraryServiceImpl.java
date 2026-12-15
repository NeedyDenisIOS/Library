package domain.service;

import domain.exception.*;
import domain.model.LibraryItem;
import domain.model.Loan;
import domain.model.Reader;
import domain.repository.BookRepository;
import domain.repository.LoanRepository;
import domain.repository.ReaderRepository;

import java.util.*;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.stream.Collectors;

public class LibraryServiceImpl implements LibraryService {

    private final BookRepository bookRepository;
    private final ReaderRepository readerRepository;
    private final LoanRepository loanRepository;

    public LibraryServiceImpl(BookRepository bookRepository, ReaderRepository readerRepository, LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.readerRepository = readerRepository;
        this.loanRepository = loanRepository;
    }

    @Override
    public void addBook(LibraryItem book) {
        if (bookRepository.findById(book.getId()) != null) {
            throw new BookWithIdAlreadyExistsException(book.getId());
        }
        bookRepository.save(book);
    }

    @Override
    public void removeBook(long id) {
        if (bookRepository.findById(id) == null) {
            throw new BookNotFoundException(id);
        }
        for (Reader r : readerRepository.findAll()) {
            if (r.getBorrowedBookId().contains(id)) {
                throw new BookAlreadyIssuedException(id);
            }
        }
        bookRepository.delete(id);
    }

    @Override
    public LibraryItem findBook(long id) {
        LibraryItem book = bookRepository.findById(id);
        if (book == null) {
            throw new BookNotFoundException(id);
        }
        return book;
    }

    @Override
    public List<LibraryItem> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public void addReader(Reader reader) {
        if (readerRepository.findReaderById(reader.getId()) != null) {
            throw new ReaderWithIdAlreadyExistsException(reader.getId());
        }
        readerRepository.save(reader);
    }

    @Override
    public void removeReader(long id) {
        if (readerRepository.findReaderById(id) == null) {
            throw new ReaderNotFoundException(id);
        }
        readerRepository.delete(id);
    }

    @Override
    public Reader findReader(long id) {
        Reader reader = readerRepository.findReaderById(id);
        if (reader == null) {
            throw new ReaderNotFoundException(id);
        }
        return reader;
    }

    @Override
    public List<Reader> getAllReaders() {
        return readerRepository.findAll();
    }

    @Override
    public void issueBook(long bookId, long readerId) {
        LibraryItem book = bookRepository.findById(bookId);
        if (book == null) throw new BookNotFoundException(bookId);

        Reader reader = readerRepository.findReaderById(readerId);
        if (reader == null) throw new ReaderNotFoundException(readerId);

        for (Reader r : readerRepository.findAll()) {
            if (r.getBorrowedBookId().contains(bookId)) {
                throw new BookAlreadyIssuedException(bookId);
            }
            reader.getBorrowedBookId().add(bookId);
            readerRepository.save(reader);

            loanRepository.save(new Loan(bookId, readerId, Loan.Action.BORROW));
        }
    }

    @Override
    public void returnBook(long bookId, long readerId) {
        Reader reader = readerRepository.findReaderById(readerId);
        if (reader == null) throw new ReaderNotFoundException(readerId);
        if (!reader.getBorrowedBookId().contains(bookId)) {
            throw new BookNotFoundException(bookId);
        }
        reader.getBorrowedBookId().remove(bookId);
        readerRepository.save(reader);

        loanRepository.save(new Loan(bookId, readerId, Loan.Action.RETURN));
    }

    @Override
    public List<Loan> getHistory() {
        return loanRepository.findAll();
    }

    @Override
    public List<LibraryItem> getBooksByAuthorSortedByYear(String author) {
        return bookRepository.findAll().stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .sorted(Comparator.comparingInt(LibraryItem::getYear))
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, Long> getBookCountByGenre(String genre) {
        return bookRepository.findAll().stream()
                .collect(Collectors.groupingBy(LibraryItem::getGenre, Collectors.counting()));
    }

    @Override
    public double getAverageYear() {
        return bookRepository.findAll().stream()
                .mapToInt(LibraryItem::getYear)
                .average()
                .orElse(0);
    }

    @Override
    public List<LibraryItem> getTopNBooks(int n, boolean oldest) {
        Comparator<LibraryItem> comparator = Comparator.comparingInt(LibraryItem::getYear);
        if (!oldest) {
            comparator = comparator.reversed();
        }

        return bookRepository.findAll().stream()
                .sorted(comparator)
                .limit(n)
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
        return bookRepository.findAll().stream()
                .collect(Collectors.groupingBy(LibraryItem::getAuthor, Collectors.counting()));
    }
}
