package com.example.bank_system.service.impl;

import com.example.bank_system.entity.Card;
import com.example.bank_system.entity.Transfer;
import com.example.bank_system.enums.CardStatus;
import com.example.bank_system.enums.TransferStatus;
import com.example.bank_system.exception.BadRequestException;
import com.example.bank_system.exception.ForbiddenException;
import com.example.bank_system.exception.NotFoundException;
import com.example.bank_system.repository.CardRepository;
import com.example.bank_system.repository.TransferRepository;
import com.example.bank_system.service.TransferService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {

    private final CardRepository cardRepository;
    private final TransferRepository transferRepository;


    @Override
    @Transactional
    public Transfer transfer(UUID userId, UUID fromCardId, UUID toCardId, BigDecimal amount) {

        Card fromCard = cardRepository.findById(fromCardId)
                .orElseThrow(() -> new NotFoundException("Source card not found"));

        Card toCard = cardRepository.findById(toCardId)
                .orElseThrow(() -> new NotFoundException("Destination card not found"));

        validateCards(fromCard, toCard);

        if (!fromCard.getOwner().getId().equals(userId)) {
            throw new ForbiddenException("Card does not belong to the user");
        }

        validateBalance(fromCard, amount);


        fromCard.setBalance(fromCard.getBalance().subtract(amount));
        toCard.setBalance(toCard.getBalance().add(amount));

        cardRepository.save(fromCard);
        cardRepository.save(toCard);

        Transfer transfer = Transfer.builder()
                .fromCard(fromCard)
                .toCard(toCard)
                .amount(amount)
                .status(TransferStatus.SUCCESS)
                .createdAt(LocalDateTime.now())
                .build();

       return transferRepository.save(transfer);
    }


    private void validateCards(Card fromCard, Card toCard) {

        if (fromCard.getId().equals(toCard.getId())) {
            throw new BadRequestException("Cannot transfer to the same card");
        }

        if (fromCard.getStatus() != CardStatus.ACTIVE) {
            throw new BadRequestException("Source card is not active");
        }

        if (toCard.getStatus() != CardStatus.ACTIVE) {
            throw new BadRequestException("Destination card is not active");
        }
    }

    private void validateBalance(Card fromCard, BigDecimal amount) {

        if (fromCard.getBalance().compareTo(amount) < 0) {
            throw new BadRequestException("Insufficient funds");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Amount must be positive");
        }
    }
}
