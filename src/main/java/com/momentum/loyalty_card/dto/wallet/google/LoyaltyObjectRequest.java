package com.momentum.loyalty_card.dto.wallet.google;

public class LoyaltyObjectRequest {
    private String id;
    private String classId;
    private String state;
    private Account account;
    private LoyaltyPoints loyaltyPoints;

    public LoyaltyObjectRequest(){}

    public LoyaltyObjectRequest(String id, String classId, String state, Account account, LoyaltyPoints loyaltyPoints) {
        this.id = id;
        this.classId = classId;
        this.state = state;
        this.account = account;
        this.loyaltyPoints = loyaltyPoints;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getClassId() {
        return classId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public LoyaltyPoints getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(LoyaltyPoints loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }
}
