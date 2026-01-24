package com.momentum.loyalty_card.dto.wallet.google;

import java.awt.*;

public class LoyaltyClassRequest {

    private String id;
    private String issuerName;
    private String programName;
    private String reviewStatus;
    private String programLogo;

    public LoyaltyClassRequest(){};
    public LoyaltyClassRequest(String id, String issuerName, String programName, String reviewStatus, String programLogo) {
        this.id = id;
        this.issuerName = issuerName;
        this.programName = programName;
        this.reviewStatus = reviewStatus;
        this.programLogo = programLogo;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIssuerName() {
        return issuerName;
    }

    public void setIssuerName(String issuerName) {
        this.issuerName = issuerName;
    }

    public String getProgramName() {
        return programName;
    }

    public void setProgramName(String programName) {
        this.programName = programName;
    }

    public String getReviewStatus() {
        return reviewStatus;
    }

    public void setReviewStatus(String reviewStatus) {
        this.reviewStatus = reviewStatus;
    }

    public String getProgramLogo() {
        return programLogo;
    }

    public void setProgramLogo(String programLogo) {
        this.programLogo = programLogo;
    }
}
