package com.example.bank_system.controller;

import com.example.bank_system.dto.transfer.TransferRequest;
import com.example.bank_system.dto.transfer.TransferResponse;
import com.example.bank_system.entity.Transfer;
import com.example.bank_system.mapper.TransferMapper;
import com.example.bank_system.security.SecurityUserDetails;
import com.example.bank_system.service.TransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/transfer")
@RequiredArgsConstructor
public class TransferController {

    private final TransferService transferService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransferResponse transfer(@AuthenticationPrincipal SecurityUserDetails userDetails, @RequestBody @Valid TransferRequest request) {

        UUID userId = userDetails.getUser().getId();

        Transfer transfer = transferService.transfer(
                userId,
                request.fromCardId(),
                request.toCardId(),
                request.amount()
        );

        return TransferMapper.toResponse(transfer);
    }
}