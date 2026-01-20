package com.momentum.loyalty_card.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                // Desactivamos CSRF para APIs (importante para POST luego)
                .csrf(csrf -> csrf.disable())

                // Reglas de autorización
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/test/**").permitAll()
                        .anyRequest().authenticated()
                )

                // Autenticación básica (temporal)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
