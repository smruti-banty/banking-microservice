package com.mobank.accounts.domain;

import com.mobank.accounts.domain.helper.Auditing;
import com.mobank.accounts.domain.helper.RemoveFlag;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import java.util.UUID;

@Entity
@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Customer extends Auditing {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID customerId;

    private String customerName;

    @Column(unique = true)
    private String customerEmail;

    @Column(unique = true)
    private String customerPhoneNumber;

    private String customerPassword;

    @OneToOne
    @JoinColumn(name = "customer_account_number")
    @Cascade(CascadeType.ALL)
    private Account account;

    @Embedded
    private RemoveFlag removeFlag;
}
