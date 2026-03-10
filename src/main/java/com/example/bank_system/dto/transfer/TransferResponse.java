package com.example.bank_system.dto.transfer;

import com.example.bank_system.enums.TransferStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransferResponse(

        UUID id,

        UUID fromCardId,

        UUID toCardId,

        BigDecimal amount,

        TransferStatus status,

        LocalDateTime createdAt) {
}
