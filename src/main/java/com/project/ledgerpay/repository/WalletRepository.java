package com.project.ledgerpay.repository;

import com.project.ledgerpay.entity.Wallet;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class WalletRepository {
    private final Map<Long, Wallet> wallets = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public Wallet save(Wallet wallet) {
        if (wallet.getId() == null) {
            wallet.setId(nextId.getAndIncrement());
        }
        wallets.put(wallet.getId(), wallet);
        return wallet;
    }

    public Optional<Wallet> findById(Long id) {
        return Optional.ofNullable(wallets.get(id));
    }
}
