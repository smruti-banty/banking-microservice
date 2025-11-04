package com.mobank.cards.mapper;

import com.mobank.cards.domain.Card;
import com.mobank.cards.dto.CardDTO;
import com.mobank.cards.dto.CardUpdateDTO;
import org.springframework.beans.BeanUtils;

public class CardMapper {
    private CardMapper() {}

    public static Card convertDTO(CardDTO dto) {
        var card = new Card();
        BeanUtils.copyProperties(dto, card);
        return card;
    }

    public static Card convertDTO(CardUpdateDTO dto) {
        var card = new Card();
        BeanUtils.copyProperties(dto, card);
        return card;
    }

    public static CardDTO convertDTO(Card card) {
        var accountNumber = card.getCustomerAccountNumber();
        var cardNumber = card.getCardNumber();
        var cardName = card.getCardName();
        var cardLimit = card.getCardLimit();
        var availableLimit = card.getAvailableLimit();

        return new CardDTO(accountNumber, cardNumber, cardName, cardLimit, availableLimit);
    }
}
