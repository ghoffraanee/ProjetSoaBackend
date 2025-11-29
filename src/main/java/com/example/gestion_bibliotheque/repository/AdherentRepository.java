package com.example.gestion_bibliotheque.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion_bibliotheque.model.Adherent;

public interface AdherentRepository extends JpaRepository<Adherent, Long> {

    // Méthode personnalisée pour trouver un Adhérent par son email
    Optional<Adherent> findByEmail(String email);
    List<Adherent> findByRoleNot(String role);
}