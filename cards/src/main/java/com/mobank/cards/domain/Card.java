package com.mobank.cards.domain;

import com.mobank.cards.domain.helper.Auditing;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Card extends Auditing {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID cardId;
    private long customerAccountNumber;
    @Column(unique = true)
    private String cardNumber;
    private String cardName;
    private double cardLimit;
    private double availableLimit;
}
