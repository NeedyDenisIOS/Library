package domain.service;

import domain.exception.BookAlreadyIssuedException;
import domain.exception.BookNotFoundException;
import domain.exception.ReaderNotFoundException;
import domain.model.LibraryItem;
import domain.model.Loan;
import domain.model.Reader;
import domain.repository.LibraryItemRepository;
import domain.repository.LoanRepository;
import domain.repository.ReaderRepository;

import java.util.List;

public class LoanServiceImpl implements LoanService{

    private final LibraryItemRepository libraryItemRepository;
    private final ReaderRepository readerRepository;
    private final LoanRepository loanRepository;

    public LoanServiceImpl(LibraryItemRepository libraryItemRepository, ReaderRepository readerRepository, LoanRepository loanRepository) {
        this.libraryItemRepository = libraryItemRepository;
        this.readerRepository = readerRepository;
        this.loanRepository = loanRepository;
    }

    @Override
    public void issueBook(long bookId, long readerId) {
        LibraryItem book = libraryItemRepository.findById(bookId);
        if (book == null) throw new BookNotFoundException(bookId);

        Reader reader = readerRepository.findReaderById(readerId);
        if (reader == null) {
            throw new ReaderNotFoundException(readerId);
        }

        if (readerRepository.findAll().stream()
                .anyMatch(r -> r.getBorrowedBookId().contains(bookId))) {
            throw new BookAlreadyIssuedException(bookId);
        }
            reader.getBorrowedBookId().add(bookId);
            readerRepository.save(reader);

            loanRepository.save(new Loan(bookId, readerId, Loan.Action.BORROW));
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
}
