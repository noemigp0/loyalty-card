package com.momentum.loyalty_card.client.wallet;

import com.momentum.loyalty_card.config.wallet.GoogleWalletProperties;
import com.momentum.loyalty_card.dto.wallet.LoyaltyClass;
import org.springframework.stereotype.Service;

@Service
public class GoogleWalletClientImpl implements GoogleWalletClient{
    private final GoogleWalletProperties properties;

    public GoogleWalletClientImpl(GoogleWalletProperties properties){
        this.properties = properties;
    }

    @Override
    public void createLoyaltyClass(LoyaltyClass loyaltyClass) {
        System.out.println("Creating Loyalty Class: " + loyaltyClass.getId());

    }
}
