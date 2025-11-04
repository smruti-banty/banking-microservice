package com.mobank.cards.repository;

import com.mobank.cards.domain.Card;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CardRepository extends JpaRepository<Card, UUID> {
    Optional<Card> findByCustomerAccountNumber(long accountNumber);
}
