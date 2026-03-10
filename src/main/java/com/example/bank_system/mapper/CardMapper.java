package com.example.bank_system.mapper;

import com.example.bank_system.dto.card.CardResponse;
import com.example.bank_system.entity.Card;

public class CardMapper {

    public CardMapper() {
    }

    public static CardResponse toResponse(Card card) {
        String maskedNumber = "**** **** **** " + card.getLastFourDigits();

        return new CardResponse(
                card.getId(),
                maskedNumber,
                card.getBalance(),
                card.getStatus(),
                card.getExpirationDate()
        );
    }
}
