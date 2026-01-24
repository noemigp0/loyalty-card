package com.momentum.loyalty_card.dto.wallet.google;

public class LoyaltyPoints {
    private Balance balance;
    public LoyaltyPoints(){}
    public LoyaltyPoints(Balance balance) {
        this.balance = balance;
    }

    public Balance getBalance() {
        return balance;
    }

    public void setBalance(Balance balance) {
        this.balance = balance;
    }
}
