package com.example.gestion_bibliotheque.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.gestion_bibliotheque.model.Livre;

// JpaRepository fournit automatiquement les méthodes CRUD de base
public interface LivreRepository extends JpaRepository<Livre, Long> {
    
    // Vous pouvez ajouter des méthodes de recherche spécifiques ici si nécessaire
    List<Livre> findByAuteurContainingIgnoreCase(String auteur);
}
