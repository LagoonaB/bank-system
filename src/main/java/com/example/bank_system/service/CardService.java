package com.example.bank_system.service;

import com.example.bank_system.entity.Card;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CardService {

    Card createCard(UUID ownerId);

    Page<Card> getUserCards(UUID userId, Pageable pageable);

    Card blockCard(UUID cardId);

    Card activateCard(UUID cardId);
}
