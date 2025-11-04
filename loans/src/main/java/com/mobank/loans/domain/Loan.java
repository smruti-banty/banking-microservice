package com.mobank.loans.domain;

import com.mobank.loans.domain.helper.Audit;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Loan extends Audit {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID loanId;
    private long customerAccountNumber;
    private double loanAmount;
    private int loanTenure;
    private double loanInterestRate;
    private double amountPaid;
    private double outstandingAmount;
}
