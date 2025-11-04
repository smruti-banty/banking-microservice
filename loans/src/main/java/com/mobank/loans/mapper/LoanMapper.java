package com.mobank.loans.mapper;

import com.mobank.loans.domain.Loan;
import com.mobank.loans.dto.LoanDTO;
import org.springframework.beans.BeanUtils;

public class LoanMapper {
    private LoanMapper() {}

    public static Loan convertDTO(LoanDTO dto) {
        var loan = new Loan();
        BeanUtils.copyProperties(dto, loan);
        return loan;
    }

    public static LoanDTO convertDto(Loan loan) {
        var customerAccountNumber = loan.getCustomerAccountNumber();
        var loanAmount = loan.getLoanAmount();
        var loanTenure = loan.getLoanTenure();
        var loanInterestRate = loan.getLoanInterestRate();
        var amountPaid = loan.getAmountPaid();
        var outstandingAmount = loan.getOutstandingAmount();

        return new LoanDTO(customerAccountNumber, loanAmount, loanTenure,
                loanInterestRate, amountPaid, outstandingAmount);
    }
}
