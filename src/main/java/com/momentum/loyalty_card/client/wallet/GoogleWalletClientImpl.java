package com.momentum.loyalty_card.client.wallet;

import com.momentum.loyalty_card.config.wallet.GoogleWalletProperties;
import com.momentum.loyalty_card.dto.wallet.LoyaltyClass;
import com.momentum.loyalty_card.dto.wallet.LoyaltyObject;
import com.momentum.loyalty_card.dto.wallet.google.*;
import com.momentum.loyalty_card.service.wallet.WalletAuthService;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class GoogleWalletClientImpl implements GoogleWalletClient{
    //private final GoogleWalletProperties properties;
    private final RestTemplate restTemplate;
    private final WalletAuthService walletAuthService;

    public GoogleWalletClientImpl(GoogleWalletProperties properties, RestTemplate restTemplate,
                                  WalletAuthService walletAuthService){

        this.restTemplate = restTemplate;
        this.walletAuthService = walletAuthService;
    }

    @Override
    public void createLoyaltyClass(LoyaltyClass loyaltyClass) {
        LoyaltyClassRequest body = toRequest(loyaltyClass);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(walletAuthService.getAccessToken());

        HttpEntity<LoyaltyClassRequest> entity =
                new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                "https://walletobjects.googleapis.com/walletobjects/v1/loyaltyClass",
                entity,
                String.class
        );

        System.out.println("Google Wallet response: " + response.getStatusCode());
    }



    private LoyaltyClassRequest toRequest(LoyaltyClass loyaltyClass) {


        LoyaltyClassRequest req = new LoyaltyClassRequest();
        req.setId(loyaltyClass.getId());
        req.setIssuerName(loyaltyClass.getIssuerName());
        req.setProgramName(loyaltyClass.getProgramName());
        req.setReviewStatus("UNDER_REVIEW");
        req.setProgramLogo(loyaltyClass.getProgramLogoUrl());
        return req;
    }

    private LoyaltyObjectRequest toObjectRequest(LoyaltyObject obj) {

        Account account = new Account();
        account.setId(obj.getAccountId());
        account.setName(obj.getAccountName());

        Balance balance = new Balance();
        balance.setValue(obj.getPoints());

        LoyaltyPoints points = new LoyaltyPoints();
        points.setBalance(balance);

        LoyaltyObjectRequest req = new LoyaltyObjectRequest();
        req.setId(obj.getId());
        req.setClassId(obj.getClassId());
        req.setState("ACTIVE");
        req.setAccount(account);
        req.setLoyaltyPoints(points);

        return req;
    }

    public void createLoyaltyObject(LoyaltyObject loyaltyObject) {

        LoyaltyObjectRequest body = toObjectRequest(loyaltyObject);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(walletAuthService.getAccessToken());

        HttpEntity<LoyaltyObjectRequest> entity =
                new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                "https://walletobjects.googleapis.com/walletobjects/v1/loyaltyObject",
                entity,
                String.class
        );

        System.out.println("Create Loyalty Object response: " + response.getStatusCode());
    }



}
