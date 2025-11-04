package com.mobank.loans.service.impl;

import com.mobank.loans.domain.Loan;
import com.mobank.loans.repository.LoanRepository;
import com.mobank.loans.service.ILoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements ILoanService {
    private final LoanRepository repository;

    @Override
    public Loan createLoan(Loan loan) {
        repository.save(loan);
        return loan;
    }

    @Override
    public Loan updateLoan(long accountNumber, Loan loan) {
        var existingLoan = getLoanByAccountNumber(accountNumber);
        existingLoan.setLoanAmount(loan.getLoanAmount());
        existingLoan.setLoanTenure(loan.getLoanTenure());
        existingLoan.setLoanInterestRate(loan.getLoanInterestRate());
        existingLoan.setAmountPaid(existingLoan.getAmountPaid());
        existingLoan.setOutstandingAmount(existingLoan.getOutstandingAmount());

        repository.save(existingLoan);

        return existingLoan;
    }

    @Override
    public Loan deleteLoan(long accountNumber) {
        var loan = getLoanByAccountNumber(accountNumber);
        repository.delete(loan);
        return loan;
    }

    @Override
    public List<Loan> getLoans() {
        return repository.findAll();
    }

    @Override
    public Loan getLoanByAccountNumber(long accountNumber) {
        return repository
                .findByCustomerAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
    }
}
