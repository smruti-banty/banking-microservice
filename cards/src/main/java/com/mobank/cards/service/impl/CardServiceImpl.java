package com.mobank.cards.service.impl;

import com.mobank.cards.domain.Card;
import com.mobank.cards.repository.CardRepository;
import com.mobank.cards.service.ICardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements ICardService {
    private final CardRepository repository;
    @Override
    public Card createCard(Card card) {
        repository.save(card);
        return card;
    }

    @Override
    public Card updateCard(long accountNumber, Card card) {
        var existingCard = getByAccountNumber(accountNumber);
        existingCard.setCardLimit(card.getCardLimit());
        existingCard.setCardName(card.getCardName());
        existingCard.setCardNumber(card.getCardNumber());
        existingCard.setAvailableLimit(card.getAvailableLimit());

        return existingCard;
    }

    @Override
    public Card deleteCard(long accountNumber) {
        var card = getByAccountNumber(accountNumber);
        repository.delete(card);
        return card;
    }

    @Override
    public Card getByAccountNumber(long accountNumber) {
        return repository.findByCustomerAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Card not found"));
    }

    @Override
    public List<Card> getCards() {
        return repository.findAll();
    }
}
