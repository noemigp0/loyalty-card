package com.momentum.loyalty_card.client.wallet;

import com.momentum.loyalty_card.dto.wallet.LoyaltyClass;
import com.momentum.loyalty_card.dto.wallet.LoyaltyObject;

public interface GoogleWalletClient {
    void createLoyaltyClass(LoyaltyClass loyaltyClass);
    void createLoyaltyObject(LoyaltyObject loyaltyObject);
}
