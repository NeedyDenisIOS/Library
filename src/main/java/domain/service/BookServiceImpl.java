package domain.service;

import domain.exception.BookAlreadyIssuedException;
import domain.exception.BookNotFoundException;
import domain.exception.BookWithIdAlreadyExistsException;
import domain.model.LibraryItem;
import domain.model.Reader;
import domain.repository.LibraryItemRepository;
import domain.repository.ReaderRepository;

import java.util.List;

public class BookServiceImpl implements BookService{

    private final LibraryItemRepository bookRepository;
    private final ReaderRepository readerRepository;

    public BookServiceImpl(LibraryItemRepository bookRepository, ReaderRepository readerRepository) {
        this.bookRepository = bookRepository;
        this.readerRepository = readerRepository;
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
        if (readerRepository.findAll().stream()
                .anyMatch(r -> r.getBorrowedBookId().contains(id))) {
            throw new BookAlreadyIssuedException(id);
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
}
