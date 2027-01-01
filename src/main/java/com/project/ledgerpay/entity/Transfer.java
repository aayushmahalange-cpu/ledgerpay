package com.project.ledgerpay.entity;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name="transfers")
public class Transfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY,optional = false)
    @JoinColumn(name="from_wallet_id",nullable = false) //null for deposits
    private Wallet fromWallet;

    @ManyToOne(fetch=FetchType.LAZY,optional = false)
    @JoinColumn(name="to_wallet_id",nullable = false)
    private Wallet toWallet;

    @Column(nullable = false)
    private long amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransferType type;

    @Column(name="idempotency_key")
    private String idempotencyKey;

    @Column(name="created_at",nullable=false,updatable = false)
    private Instant createdAt=Instant.now();

    protected Transfer(){}
    public Transfer(TransferType type, Wallet fromWallet, Wallet toWallet, long amount,
                    TransferStatus status, String idempotencyKey) {
        this.type = type;
        this.fromWallet = fromWallet;
        this.toWallet = toWallet;
        this.amount = amount;
        this.status = status;
        this.idempotencyKey = idempotencyKey;
    }

    public Long getId(){return id;}
    public Wallet getFromWallet(){return fromWallet;}
    public Wallet getToWallet(){return toWallet;}
    public long getAmount(){return amount;}
    public TransferType getType() { return type; }
    public TransferStatus getStatus() { return status; }   // was geStatus String getIdempotencyKey(){return idempotencyKey;}
    public Instant getCreatedAt(){return createdAt;}


}
