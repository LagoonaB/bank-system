package com.example.bank_system.controller;


import com.example.bank_system.dto.card.CardRequest;
import com.example.bank_system.dto.card.CardResponse;
import com.example.bank_system.entity.Card;
import com.example.bank_system.mapper.CardMapper;
import com.example.bank_system.security.SecurityUserDetails;
import com.example.bank_system.service.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public CardResponse createCard(@RequestBody @Valid CardRequest request) {

        Card card = cardService.createCard(request.ownerId());

        return CardMapper.toResponse(card);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping
    public Page<CardResponse> getUserCards(
            @AuthenticationPrincipal SecurityUserDetails userDetails,
            @PathVariable UUID userId,
            @PageableDefault(size = 10)  Pageable pageable
    ) {

        return cardService
                .getUserCards(userId, pageable)
                .map(CardMapper::toResponse);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{cardId}/block")
    public CardResponse blockCard(@PathVariable UUID cardId) {

        Card card = cardService.blockCard(cardId);

        return CardMapper.toResponse(card);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PostMapping("/{cardId}/activate")
    public CardResponse activateCard(@PathVariable UUID cardId) {

        Card card = cardService.activateCard(cardId);

        return CardMapper.toResponse(card);
    }
}
