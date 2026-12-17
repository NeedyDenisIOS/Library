package domain.service;

import domain.model.Loan;

import java.util.List;

public interface LoanService {

    void issueBook(long bookId, long readerId);
    void returnBook(long bookId, long readerId);
    List<Loan> getHistory();
}
