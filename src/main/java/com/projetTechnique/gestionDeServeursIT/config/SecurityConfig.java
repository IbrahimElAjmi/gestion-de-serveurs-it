package com.projetTechnique.gestionDeServeursIT.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        // Désactive la protection CSRF et autorise toutes les requêtes
        // Indispensable pour tester les POST/PUT avec Postman sans login
        // Désactiver CSRF pour H2 et tests
                http.csrf(csrf -> csrf.disable())

                // Autoriser toutes les requêtes
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())

                // IMPORTANT pour H2 console (iframe)
                .headers(headers -> headers.frameOptions(frame -> frame.disable()));


        return http.build();
    }
}