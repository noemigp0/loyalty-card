package com.momentum.loyalty_card.service.wallet;

import com.google.api.client.util.Value;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.auth.oauth2.ServiceAccountCredentials;
import com.momentum.loyalty_card.config.wallet.GoogleWalletProperties;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.security.interfaces.RSAPrivateKey;
import java.util.List;
import java.util.Map;

@Service
public class WalletAuthServiceImpl implements WalletAuthService {

    private final GoogleWalletProperties properties;

    public WalletAuthServiceImpl(GoogleWalletProperties properties) {
        this.properties = properties;
    }

    @Override

    public String generateSignedJWT() {
        try {
            String credentialsPath = properties.getCredentialsPath();

            System.out.println("credentialsPath = " + credentialsPath);

            ServiceAccountCredentials credentials =
                    ServiceAccountCredentials.fromStream(
                            new ClassPathResource(
                                    credentialsPath.replace("classpath:", "")
                            ).getInputStream()
                    );

            RSAPrivateKey privateKey = (RSAPrivateKey) credentials.getPrivateKey();
            String clientEmail = credentials.getClientEmail();

            JWSSigner signer = new RSASSASigner(privateKey);

            JWTClaimsSet claims = new JWTClaimsSet.Builder()
                    .issuer(clientEmail)
                    .audience("google")
                    .claim("iss", clientEmail)
                    .claim("typ", "savetowallet")
                    .claim("payload", Map.of(
                            "loyaltyObjects", List.of()
                    ))
                    .build();

            SignedJWT signedJWT = new SignedJWT(
                    new JWSHeader(JWSAlgorithm.RS256),
                    claims
            );

            signedJWT.sign(signer);

            return signedJWT.serialize();

        } catch (Exception e) {
            throw new RuntimeException("Error generating signed JWT", e);
        }
    }


}
