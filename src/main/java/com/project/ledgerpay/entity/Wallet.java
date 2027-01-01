package com.project.ledgerpay.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.DialectOverride;

import java.time.Instant;


@Entity
@Table(name="wallets")
public class Wallet {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch=FetchType.LAZY,optional=false)
    @JoinColumn(name="user_id",nullable = false,unique = true)
    private User user;

    @Column(nullable = false)
    private long balance;

    @Column(name = "is_system", nullable = false, updatable = false)
    private boolean systemWallet;

    @Version
    private long version;

    @Column(name="created_at",nullable = false,updatable = false)
    private Instant createdAt= Instant.now();

    protected Wallet(){}

    public Wallet(User user){
        this.user=user;
    }

    public Long getId(){ return id;}
    public Long getUserId(){return user.getId();}
    public long getBalance(){return balance;};
    public void setBalance(long balance){this.balance=balance;}
}
