package com.example.bank_system.dto.transfer;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferRequest(

        @NotNull
        UUID fromCardId,

        @NotNull
        UUID toCardId,

        @NotNull
        @Positive
        @Digits(integer = 12, fraction = 2)
        BigDecimal amount
) {
}
