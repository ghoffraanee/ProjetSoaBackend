package com.example.gestion_bibliotheque.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod; 
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Désactive CSRF pour les API REST
            .authorizeHttpRequests(auth -> auth
                // Permet l'accès public à l'inscription (POST)
                .requestMatchers(HttpMethod.POST, "/api/adherents/inscription").permitAll() 
                // Permet l'accès public à la création de livre (pour l'amorçage)
                .requestMatchers(HttpMethod.POST, "/api/livres").permitAll() 
                
                // Restriction ADMIN pour la liste
                .requestMatchers(HttpMethod.GET, "/api/adherents").hasRole("ADMIN")
                
                // NOUVEAU: Restriction ADMIN pour la suppression
                .requestMatchers(HttpMethod.DELETE, "/api/adherents/{id}").hasRole("ADMIN")
                
                // L'accès à un adhérent spécifique nécessite une authentification (peut être ADMIN ou l'adhérent lui-même, logique gérée dans le contrôleur)
                .requestMatchers(HttpMethod.GET, "/api/adherents/{id}").authenticated()
                
                // Tous les autres endpoints nécessitent une authentification de base
                .anyRequest().authenticated() 
            )
            .httpBasic(); // Active l'authentification de base (Basic Auth)

        return http.build();
    }

    // Bean pour le chiffrement des mots de passe
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}