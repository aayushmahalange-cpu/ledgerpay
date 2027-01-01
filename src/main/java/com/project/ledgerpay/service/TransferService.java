package com.project.ledgerpay.service;

import com.project.ledgerpay.entity.*;
import com.project.ledgerpay.exception.BadRequestException;
import com.project.ledgerpay.exception.InsufficientBalanceException;
import com.project.ledgerpay.exception.NotFoundException;
import com.project.ledgerpay.repository.LedgerEntryRepository;
import com.project.ledgerpay.repository.TransferRepository;
import com.project.ledgerpay.repository.WalletRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.web.accept.NotAcceptableApiVersionException;
@Service
public class TransferService {
    private final WalletRepository walletRepository;
    private final TransferRepository transferRepository;
    private final LedgerEntryRepository ledgerEntryRepository;

    public TransferService(WalletRepository walletRepository, TransferRepository transferRepository,
                           LedgerEntryRepository ledgerEntryRepository) {
        this.walletRepository = walletRepository;
        this.transferRepository = transferRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
    }

    @Transactional
    public Wallet deposit(String email , long amount){
        Long bankId=walletRepository.findSystemWalletId();
        Long userId=walletRepository.findIdByUserEmail(email).orElseThrow(()-> new NotFoundException("Wallet not found"));

        lockInOrder(bankId,userId);
        Wallet bank=getWallet(bankId);
        Wallet user=getWallet(userId);

        moveMoney(TransferType.DEPOSIT,bank,user,amount);
        return user;
    }

    @Transactional
    public Transfer transfer(String email,Long toWalletId,long amount){
        Long fromWalletId=walletRepository.findIdByUserEmail(email).orElseThrow(()->new NotFoundException("Wallet not found"));

        if(fromWalletId.equals(toWalletId)){
            throw new BadRequestException("You cannot send money to yourself");
        }

        if(!walletRepository.existsById(toWalletId) || toWalletId.equals(walletRepository.findSystemWalletId())){
            throw new NotFoundException("Receiver wallet not found");
        }

        lockInOrder(fromWalletId,toWalletId);
        Wallet from=getWallet(fromWalletId);
        Wallet to =getWallet(toWalletId);

        if(from.getBalance()<amount){
            throw new InsufficientBalanceException("Insufficient balance");
        }

        return moveMoney(TransferType.TRANSFER,from,to,amount);
    }

    private void lockInOrder(Long a,Long b){
        lock(Math.min(a,b));
        lock(Math.max(a,b));
    }

    private void lock(Long walletId){
        walletRepository.findByIdForUpdate(walletId).orElseThrow(()-> new NotFoundException("Wallet not found"));
    }

    private Wallet getWallet(Long walletId){
        return walletRepository.findById(walletId).orElseThrow(()-> new NotFoundException("Wallet not found"));
    }

    private Transfer moveMoney(TransferType type,Wallet from ,Wallet to,long amount){
        from.setBalance(Math.subtractExact(from.getBalance(),amount));
        to.setBalance(Math.addExact(to.getBalance(),amount));

        Transfer transfer=transferRepository.save(new Transfer(type,from,to,amount, TransferStatus.COMPLETED,null));

        ledgerEntryRepository.save(new LedgerEntry(from,transfer, EntryType.DEBIT,amount));
        ledgerEntryRepository.save(new LedgerEntry(to,transfer,EntryType.CREDIT,amount));
        return transfer;
    }

}
