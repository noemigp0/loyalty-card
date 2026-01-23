package com.momentum.loyalty_card.dto.wallet;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



public class LoyaltyClass {

    private String id;
    private String issuerName;
    private String programName;
    private String programLogoUrl;

    public LoyaltyClass() {

    }

    public LoyaltyClass(String id, String issuerName, String programName, String programLogoUrl) {
        this.id = id;
        this.issuerName = issuerName;
        this.programName = programName;
        this.programLogoUrl = programLogoUrl;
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

    public String getProgramLogoUrl() {
        return programLogoUrl;
    }

    public void setProgramLogoUrl(String programLogoUrl) {
        this.programLogoUrl = programLogoUrl;
    }
}
