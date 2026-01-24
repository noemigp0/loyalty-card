package com.momentum.loyalty_card.service.wallet;


import com.momentum.loyalty_card.client.wallet.GoogleWalletClient;
import com.momentum.loyalty_card.config.wallet.GoogleWalletProperties;
import com.momentum.loyalty_card.dto.wallet.LoyaltyClass;
import com.momentum.loyalty_card.dto.wallet.LoyaltyObject;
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

    //TODO Using methos to create class, create an independient method to create a class and generateSaveLink  clean
    @Override
    public String generateSaveLink() {//

        LoyaltyClass loyaltyClass = new LoyaltyClass();
        loyaltyClass.setId(properties.getIssuerId() + ".demo_loyalty_class");
        loyaltyClass.setIssuerName("Demo issuer");
        loyaltyClass.setProgramName("Demo Loyalty Program");
        loyaltyClass.setProgramLogoUrl("https://upload.wikimedia.org/wikipedia/commons/a/ab/Logo_TV_2015.png");


        googleWalletClient.createLoyaltyClass(loyaltyClass);

        String jwt = walletAuthService.generateSignedJWT();
        return "https://pay.google.com/gp/v/save/" + jwt;

        /*
        *  return "https://pay.google.com/gp/v/save/" +
            walletAuthService.generateSignedJwt();
        * */
    }

    @Override
    public String createLoyaltyObject() {
        String issuerId = properties.getIssuerId();
        String classId = issuerId + ".demo_loyalty_class";
        String objectId = issuerId + ".demo_user_003";

        LoyaltyObject loyaltyObject = new LoyaltyObject(
                objectId,
                classId,
                "user_003",
                "Demo User",
                10
        );
        googleWalletClient.createLoyaltyObject(loyaltyObject);
        String jwt = walletAuthService.generateSignedJWT();
        System.out.println("JWT = " + jwt);
        return "https://pay.google.com/gp/v/save/" + jwt;

    }


}
