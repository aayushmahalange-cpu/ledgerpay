package com.project.ledgerpay.repository;

import com.project.ledgerpay.entity.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, Long> { }