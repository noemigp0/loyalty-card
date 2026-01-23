package com.momentum.loyalty_card;

import com.momentum.loyalty_card.config.wallet.GoogleWalletProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(GoogleWalletProperties.class)
public class LoyaltyCardApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoyaltyCardApplication.class, args);
	}

}
