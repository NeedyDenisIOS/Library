package domain.repository;

import domain.model.Loan;

import java.util.ArrayList;
import java.util.List;

public interface LoanRepository {

    void save(Loan loan);
    List<Loan> findAll();
}
