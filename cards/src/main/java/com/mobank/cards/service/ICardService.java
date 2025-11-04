package com.mobank.cards.service;

import com.mobank.cards.domain.Card;

import java.util.List;

public interface ICardService {
    Card createCard(Card card);
    Card updateCard(long accountNumber, Card card);
    Card deleteCard(long accountNumber);
    Card getByAccountNumber(long accountNumber);
    List<Card> getCards();
}
