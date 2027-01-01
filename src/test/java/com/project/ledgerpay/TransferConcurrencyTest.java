package com.project.ledgerpay;

import com.project.ledgerpay.exception.InsufficientBalanceException;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertTrue;
import com.project.ledgerpay.dto.RegisterRequest;

import com.project.ledgerpay.repository.WalletRepository;
import com.project.ledgerpay.service.AuthService;
import com.project.ledgerpay.service.TransferService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;


import static org.junit.jupiter.api.Assertions.assertEquals;


@SpringBootTest(properties="spring.datasource.url=jdbc:postgresql://localhost:5432/ledgerpay_test")
public class TransferConcurrencyTest {
    @Autowired AuthService authService;
    @Autowired TransferService transferService;
    @Autowired WalletRepository walletRepository;

    @Test
    void transferMovesMoney(){
        String sender =newUser();
        String receiver=newUser();
        transferService.deposit(sender,100_000);
        transferService.transfer(sender,walletIdOf(receiver),10_000);
        assertEquals(90_000,balanceOf(sender));
        assertEquals(10_000,balanceOf(receiver));
    }

    private String newUser(){
        String email= "user-"+ UUID.randomUUID() +"@test.com";
        authService.register(new RegisterRequest(email,"password123"));
        return email;
    }

    private Long walletIdOf(String email){
        return walletRepository.findIdByUserEmail(email).orElseThrow();
    }

    private long balanceOf(String email){
        return walletRepository.findByUserEmail(email).orElseThrow().getBalance();
    }

    @Test
    void parallelTranfersNeverOverspend() throws Exception{
        String sender = newUser();
        String receiver=newUser();
        Long receiverWalletId =walletIdOf(receiver);
        transferService.deposit(sender,100_000);

        int requests=100;
        ExecutorService workers= Executors.newFixedThreadPool(requests);
        CountDownLatch start =new CountDownLatch(1);
        CountDownLatch finished =new CountDownLatch(requests);
        AtomicInteger succeeded =new AtomicInteger();
        AtomicInteger rejected=new AtomicInteger();

        for(int i=0;i<requests;i++){
            workers.submit(()->{
                try{
                    start.await();
                    transferService.transfer(sender,receiverWalletId,10_000);
                    succeeded.incrementAndGet();
                } catch(InsufficientBalanceException e){
                    rejected.incrementAndGet();
                } catch(Exception e){
                    e.printStackTrace();
                }finally {
                    finished.countDown();
                }
            });
        }

        start.countDown();
        assertTrue(finished.await(60, TimeUnit.SECONDS));
        workers.shutdown();

        assertEquals(10, succeeded.get());
        assertEquals(90,rejected.get());
        assertEquals(0,balanceOf(sender));
        assertEquals(100_000,balanceOf(receiver));
    }
    @Test
    void oppositeTransfersDoNotDeadlock() throws Exception {
        String a = newUser();
        String b = newUser();
        Long walletA = walletIdOf(a);
        Long walletB = walletIdOf(b);
        transferService.deposit(a, 100_000);
        transferService.deposit(b, 100_000);

        int requests = 100;
        ExecutorService workers = Executors.newFixedThreadPool(requests);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch finished = new CountDownLatch(requests);
        AtomicInteger succeeded = new AtomicInteger();

        for (int i = 0; i < requests; i++) {
            boolean aPaysB = i % 2 == 0;                     // take turns
            workers.submit(() -> {
                try {
                    start.await();
                    if (aPaysB) transferService.transfer(a, walletB, 1_000);
                    else        transferService.transfer(b, walletA, 1_000);
                    succeeded.incrementAndGet();
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    finished.countDown();
                }
            });
        }

        start.countDown();
        assertTrue(finished.await(60, TimeUnit.SECONDS));
        workers.shutdown();

        assertEquals(100, succeeded.get());
        assertEquals(100_000, balanceOf(a));                 // sent 50, received 50
        assertEquals(100_000, balanceOf(b));
    }
}
