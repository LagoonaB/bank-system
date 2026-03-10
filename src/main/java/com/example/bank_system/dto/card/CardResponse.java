package com.example.bank_system.dto.card;

import com.example.bank_system.enums.CardStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record CardResponse(

        UUID id,
        String maskedNumber,
        BigDecimal balance,
        CardStatus status,
        LocalDate expirationDate
) {
}
