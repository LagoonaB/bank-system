package com.example.bank_system.mapper;

import com.example.bank_system.dto.transfer.TransferResponse;
import com.example.bank_system.entity.Transfer;

public class TransferMapper {

    public TransferMapper() {
    }

    public static TransferResponse toResponse(Transfer transfer) {

        return new TransferResponse(
                transfer.getId(),
                transfer.getFromCard().getId(),
                transfer.getToCard().getId(),
                transfer.getAmount(),
                transfer.getStatus(),
                transfer.getCreatedAt()
        );
    }
}
