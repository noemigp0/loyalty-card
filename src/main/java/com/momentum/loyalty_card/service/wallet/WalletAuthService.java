package com.momentum.loyalty_card.service.wallet;

public interface WalletAuthService {
    String generateSignedJWT();
    String getAccessToken();

}
