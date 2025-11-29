package com.example.gestion_bibliotheque.model;

import org.springframework.security.core.GrantedAuthority;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Cette classe simple enveloppe le nom du rôle (ex: "ADHERENT")
// et implémente GrantedAuthority, tel qu'attendu par Spring Security.
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Role implements GrantedAuthority {

    // Le nom du rôle (ex: "ROLE_ADHERENT" ou simplement "ADHERENT")
    private String authority; 

    // Implémentation de la méthode de l'interface GrantedAuthority
    @Override
    public String getAuthority() {
        return authority;
    }
}