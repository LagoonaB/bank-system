package com.example.bank_system.dto.card;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CardRequest(
        @NotNull
        UUID ownerId
) {}
