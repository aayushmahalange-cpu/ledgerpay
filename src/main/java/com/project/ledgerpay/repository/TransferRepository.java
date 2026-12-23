package com.project.ledgerpay.repository;

import com.project.ledgerpay.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer, Long> { }