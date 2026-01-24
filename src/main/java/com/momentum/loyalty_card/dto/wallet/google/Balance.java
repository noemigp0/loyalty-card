package com.momentum.loyalty_card.dto.wallet.google;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.val;

public class Balance {
    @JsonProperty("int")
    private int value;

    public int getValue(){
        return value;
    }

    public void setValue(int value){
        this.value = value;

    }
}
