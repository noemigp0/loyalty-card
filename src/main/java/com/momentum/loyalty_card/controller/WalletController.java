package com.momentum.loyalty_card.controller;

import com.momentum.loyalty_card.service.wallet.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wallet")
public class WalletController {
    private final WalletService walletService;
    public WalletController(WalletService walletService){
        this.walletService = walletService;
    }


    @GetMapping("demo")
    public ResponseEntity<String> demo(){
        return ResponseEntity.ok(walletService.generateSaveLink());

    }
}
