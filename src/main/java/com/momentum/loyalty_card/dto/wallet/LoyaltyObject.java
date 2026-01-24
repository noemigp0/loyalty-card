package com.momentum.loyalty_card.dto.wallet;

public class LoyaltyObject {

    private String id;
    private String classId;
    private String accountId;
    private String accountName;
    private int points;

    public LoyaltyObject(){}

    public LoyaltyObject(String id, String classId, String accountId, String accountName, int points) {
        this.id = id;
        this.classId = classId;
        this.accountId = accountId;
        this.accountName = accountName;
        this.points = points;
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

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
