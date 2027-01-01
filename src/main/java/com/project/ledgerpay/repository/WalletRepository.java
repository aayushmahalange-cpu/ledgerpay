package com.project.ledgerpay.repository;

import com.project.ledgerpay.entity.Wallet;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet,Long> {
    Optional<Wallet> findByUserEmail(String email);

    @Query("select w.id from Wallet w where w.user.email =:email")
    Optional<Long> findIdByUserEmail(@Param("email") String email);

    @Query("select w.id from Wallet w where w.systemWallet =true")
    Long findSystemWalletId();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select w from Wallet w where w.id= :id")
    Optional<Wallet> findByIdForUpdate(@Param("id") Long id);
}


