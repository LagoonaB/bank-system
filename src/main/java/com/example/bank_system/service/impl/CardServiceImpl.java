package com.example.bank_system.service.impl;

import com.example.bank_system.entity.Card;
import com.example.bank_system.entity.User;
import com.example.bank_system.enums.CardStatus;
import com.example.bank_system.exception.NotFoundException;
import com.example.bank_system.repository.CardRepository;
import com.example.bank_system.repository.UserRepository;
import com.example.bank_system.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final UserRepository userRepository;


    @Override
    public Card createCard(UUID ownerId) {

        User owner = userRepository.findById(ownerId).orElseThrow(()-> new NotFoundException("User not found"));

        Card card = Card.builder()
                .owner(owner)
                .balance(BigDecimal.ZERO)
                .status(CardStatus.ACTIVE)
                .expirationDate(LocalDate.now().plusYears(4))
                .createdAt(LocalDateTime.now())
                .encryptedNumber(generateEncryptedCardNumber())
                .lastFourDigits(generateLastFourDigits())
                .build();
        return cardRepository.save(card);
    }

    @Override
    public Page<Card> getUserCards(UUID userId, Pageable pageable) {
        return cardRepository.findByOwnerId(userId, pageable);
    }

    @Override
    public Card blockCard(UUID cardId) {

        Card card = cardRepository.findById(cardId).orElseThrow(()-> new NotFoundException("Card not found"));

        card.setStatus(CardStatus.BLOCKED);
        return cardRepository.save(card);
    }

    @Override
    public Card activateCard(UUID cardId) {

        Card card = cardRepository.findById(cardId).orElseThrow(() -> new NotFoundException("Card not found"));

        card.setStatus(CardStatus.ACTIVE);

        return cardRepository.save(card);
    }

    private String generateEncryptedCardNumber() {

        String raw = UUID.randomUUID().toString().replace("-", "");

        return raw;
    }

    private String generateLastFourDigits() {

        return String.valueOf((int) (Math.random() * 9000) + 1000);
    }
}
