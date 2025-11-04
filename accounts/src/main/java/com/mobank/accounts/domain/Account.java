package com.mobank.accounts.domain;

import com.mobank.accounts.constant.AccountType;
import com.mobank.accounts.domain.helper.Auditing;
import com.mobank.accounts.domain.helper.RemoveFlag;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Account extends Auditing {
    @Id
    private long accountNumber;

    private String branchName;

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private double accountBalance;

    @OneToOne(mappedBy = "account")
    private Customer customer;

    @Embedded
    private RemoveFlag removeFlag;
}
