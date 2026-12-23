package com.project.ledgerpay.entity;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name="ledger_entries")
public class LedgerEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch =FetchType.LAZY,optional = false)
    @JoinColumn(name="wallet_id",nullable = false)
    private Wallet wallet;

    @ManyToOne(fetch =FetchType.LAZY,optional = false)
    @JoinColumn(name="transfer_id",nullable = false)
    private Transfer transfer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntryType type;

    @Column(nullable = false)
    private long amount;

    @Column(name="created_at",nullable=false,updatable = false)
    private Instant createdAt= Instant.now();

    protected LedgerEntry(){}

    public LedgerEntry(Wallet wallet,Transfer transfer, EntryType type,long amount){
        this.wallet=wallet;
        this.transfer=transfer;
        this.type=type;
        this.amount=amount;
    }

    public Long getId() { return id; }
    public Wallet getWallet() { return wallet; }
    public Transfer getTransfer() { return transfer; }
    public EntryType getType() { return type; }
    public long getAmount() { return amount; }
    public Instant getCreatedAt() { return createdAt; }
}
