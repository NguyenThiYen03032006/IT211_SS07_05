package com.it211_ss07_05.service;

import com.it211_ss07_05.model.TransactionRequest;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    public void performTransaction(TransactionRequest request) {
        System.out.println("Transfer money to: "
                + request.getWalletAddress());

        System.out.println("Amount: "
                + request.getAmount());

        System.out.println("Transaction updated successfully");
    }
}