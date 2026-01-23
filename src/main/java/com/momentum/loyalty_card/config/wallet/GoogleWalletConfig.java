package com.momentum.loyalty_card.config.wallet;

import org.springframework.context.annotation.Configuration;


@Configuration
public class GoogleWalletConfig {
    public static String keyFilePath;
    /** Service account credentials for Google Wallet APIs. */


    public GoogleWalletConfig(){
        keyFilePath = System.getenv().getOrDefault("GOOGLE_APPLICATION_CREDENTIALS", "/loyaltycardtest-485103-fad874d9c2e8.json");

    }





}
