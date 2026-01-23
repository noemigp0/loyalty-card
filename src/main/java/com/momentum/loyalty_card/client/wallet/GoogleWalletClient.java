package com.momentum.loyalty_card.client.wallet;

import com.momentum.loyalty_card.dto.wallet.LoyaltyClass;

public interface GoogleWalletClient {
    void createLoyaltyClass(LoyaltyClass loyaltyClass);
}
