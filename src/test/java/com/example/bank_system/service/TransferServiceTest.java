package com.example.bank_system.service;

import com.example.bank_system.entity.Card;
import com.example.bank_system.entity.Transfer;
import com.example.bank_system.entity.User;
import com.example.bank_system.enums.CardStatus;
import com.example.bank_system.exception.BadRequestException;
import com.example.bank_system.exception.ForbiddenException;
import com.example.bank_system.repository.CardRepository;
import com.example.bank_system.repository.TransferRepository;
import com.example.bank_system.service.impl.TransferServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TransferServiceTest {


    @Mock
    private CardRepository cardRepository;

    @Mock
    private TransferRepository transferRepository;

    @InjectMocks
    private TransferServiceImpl transferService;

    private Card fromCard;
    private Card toCard;
    private UUID userId;

    @BeforeEach
    void setup() {

        userId = UUID.randomUUID();

        User user = User.builder()
                .id(userId)
                .build();

        fromCard = Card.builder()
                .id(UUID.randomUUID())
                .owner(user)
                .balance(new BigDecimal("100"))
                .status(CardStatus.ACTIVE)
                .build();

        toCard = Card.builder()
                .id(UUID.randomUUID())
                .owner(user)
                .balance(new BigDecimal("50"))
                .status(CardStatus.ACTIVE)
                .build();


    }

    @Test
    void shouldTransferMoneySuccessfully() {

        when(cardRepository.findById(fromCard.getId()))
                .thenReturn(Optional.of(fromCard));

        when(cardRepository.findById(toCard.getId()))
                .thenReturn(Optional.of(toCard));

        when(transferRepository.save(any()))
                .thenAnswer(i -> i.getArgument(0));

        Transfer result = transferService.transfer(
                userId,
                fromCard.getId(),
                toCard.getId(),
                new BigDecimal("30")
        );

        assertThat(result.getAmount()).isEqualByComparingTo(new BigDecimal("30"));

        assertThat(fromCard.getBalance())
                .isEqualByComparingTo(new BigDecimal("70"));

        assertThat(toCard.getBalance())
                .isEqualByComparingTo(new BigDecimal("80"));
    }

    @Test
    void shouldThrowExceptionWhenBalanceIsNotEnough() {

        fromCard.setBalance(new BigDecimal("10"));

        when(cardRepository.findById(fromCard.getId()))
                .thenReturn(Optional.of(fromCard));

        when(cardRepository.findById(toCard.getId()))
                .thenReturn(Optional.of(toCard));

        assertThrows(
                BadRequestException.class,
                () -> transferService.transfer(
                        userId,
                        fromCard.getId(),
                        toCard.getId(),
                        new BigDecimal("50")
                )
        );
    }

        @Test
        void shouldThrowForbiddenWhenCardNotOwnedByUser () {

            UUID anotherUser = UUID.randomUUID();

            when(cardRepository.findById(fromCard.getId()))
                    .thenReturn(Optional.of(fromCard));

            when(cardRepository.findById(toCard.getId()))
                    .thenReturn(Optional.of(toCard));

            assertThrows(
                    ForbiddenException.class,
                    () -> transferService.transfer(
                            anotherUser,
                            fromCard.getId(),
                            toCard.getId(),
                            new BigDecimal("10")
                    )
            );
    }
}
