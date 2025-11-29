package com.example.gestion_bibliotheque.model;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
// Implémente UserDetails pour Spring Security
public class Adherent implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;

    @Column(unique = true)
    private String email;

    private String motDePasse; // doit être le mot de passe hashé

    // Rôle : Utilisation simplifiée
    private String role;

    // RELATION : Historique des emprunts
    // Utilise @JsonManagedReference pour permettre la sérialisation de ce côté (le côté parent)
    @OneToMany(mappedBy = "adherent", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("adherent-emprunts") 
    private List<Emprunt> emprunts;
    
    // Implémentations de UserDetails
    
    @Override
    // Retourne l'ensemble des rôles/permissions de l'utilisateur
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Utilise la classe Role nouvellement définie
        return Set.of(new Role(role));
    }

    @Override
    public String getPassword() {
        return motDePasse;
    }

    @Override
    public String getUsername() {
        return email;
    }

    // Le reste des méthodes est conservé tel quel pour la compatibilité Spring Security
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}