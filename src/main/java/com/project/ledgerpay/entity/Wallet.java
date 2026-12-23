package com.project.ledgerpay.entity;

public class Wallet {

    private Long id;
    private final Long userId;
    private long balance;

    public Wallet(Long userId){
        this.userId=userId;
        this.balance=0;
    }

    public Long getId(){ return id;}
    public void setId(Long id){this.id=id;}

    public Long getUserId(){return userId;}

    public long getBalance(){return balance;};
    public void setBalance(long balance){this.balance=balance;}
}
