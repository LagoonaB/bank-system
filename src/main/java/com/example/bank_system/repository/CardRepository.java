package com.example.bank_system.repository;

import com.example.bank_system.entity.Card;
import com.example.bank_system.enums.CardStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CardRepository extends JpaRepository<Card, UUID> {

    Page<Card> findByOwnerId(UUID ownerId, Pageable pageable);

    Optional<Card> findByIdAndOwnerId(UUID cardId, UUID ownerId);

    List<Card> findByStatus(CardStatus status);
}
