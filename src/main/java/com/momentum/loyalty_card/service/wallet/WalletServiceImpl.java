package com.momentum.loyalty_card.service.wallet;


import com.momentum.loyalty_card.client.wallet.GoogleWalletClient;
import com.momentum.loyalty_card.config.wallet.GoogleWalletProperties;
import com.momentum.loyalty_card.dto.wallet.LoyaltyClass;
import org.springframework.stereotype.Service;

@Service
public class WalletServiceImpl implements WalletService{
    private final WalletAuthService walletAuthService;
    private final GoogleWalletClient googleWalletClient;
    private final GoogleWalletProperties properties;
    public WalletServiceImpl(WalletAuthService walletAuthService, GoogleWalletClient googleWalletClient, GoogleWalletProperties properties) {

        this.walletAuthService = walletAuthService;
        this.googleWalletClient = googleWalletClient;
        this.properties = properties;
    }

    @Override
    public String generateSaveLink() {

        LoyaltyClass loyaltyClass = new LoyaltyClass();
        loyaltyClass.setId(properties.getIssuerId() + ".demo_loyalty_class");
        loyaltyClass.setIssuerName("Demo issuer");
        loyaltyClass.setProgramName("Demo Loyalty Program");
        loyaltyClass.setProgramLogoUrl("https://via.placeholder.com/150");

        googleWalletClient.createLoyaltyClass(loyaltyClass);

        String jwt = walletAuthService.generateSignedJWT();
        return "https://pay.google.com/gp/v/save/" + jwt;
    }




}
