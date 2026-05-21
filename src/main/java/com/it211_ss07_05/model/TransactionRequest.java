package com.it211_ss07_05.model;


import jakarta.validation.constraints.Min;

public class TransactionRequest {

    private double amount;
    private String walletAddress;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getWalletAddress() {
        return walletAddress;
    }

    public void setWalletAddress(String walletAddress) {
        this.walletAddress = walletAddress;
    }
}