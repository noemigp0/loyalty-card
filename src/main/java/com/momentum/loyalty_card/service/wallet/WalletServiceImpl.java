package com.momentum.loyalty_card.service.wallet;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class WalletServiceImpl implements WalletService{
    private final WalletAuthService walletAuthService;
    public WalletServiceImpl(WalletAuthService walletAuthService) {
        this.walletAuthService = walletAuthService;
    }

    @Override
    public String generateSaveLink() {
        String jwt = walletAuthService.generateSignedJWT();
        return "https://pay.google.com/gp/v/save/" + jwt;
    }




}
