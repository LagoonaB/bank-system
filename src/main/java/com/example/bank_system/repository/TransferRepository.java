package com.example.bank_system.repository;

import com.example.bank_system.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransferRepository extends JpaRepository<Transfer, UUID> {

    List<Transfer> findByFromCardId(UUID cardId);

    List<Transfer> findByToCardId(UUID cardId);

}
