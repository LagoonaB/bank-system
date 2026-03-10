package com.example.bank_system.service;

import com.example.bank_system.entity.Transfer;

import java.math.BigDecimal;
import java.util.UUID;

public interface TransferService {

    Transfer transfer(UUID userId, UUID fromCardId, UUID toCardId, BigDecimal amount);
}
