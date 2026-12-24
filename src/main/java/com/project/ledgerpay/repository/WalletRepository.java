package com.project.ledgerpay.repository;

import com.project.ledgerpay.entity.User;
import com.project.ledgerpay.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet,Long> {
    boolean existsByUser(User user);
}


