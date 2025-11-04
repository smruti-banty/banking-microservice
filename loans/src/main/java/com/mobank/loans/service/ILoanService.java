package com.mobank.loans.service;

import com.mobank.loans.domain.Loan;

import java.util.List;

public interface ILoanService {
    public Loan createLoan(Loan loan);
    public Loan updateLoan(long accountNumber, Loan loan);
    public Loan deleteLoan(long accountNumber);
    public List<Loan> getLoans();
    public Loan getLoanByAccountNumber(long accountNumber);
}
