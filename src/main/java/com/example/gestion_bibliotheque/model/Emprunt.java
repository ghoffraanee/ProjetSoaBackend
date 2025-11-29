package com.example.gestion_bibliotheque.model;

import java.time.LocalDate; // Importation essentielle

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Emprunt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // RELATION CRITIQUE: Livre
    // Utilise @JsonBackReference pour IGNORER la sérialisation de ce côté (le côté enfant) 
    // et couper la boucle avec la sérialisation du Livre.
    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "livre_id") 
    @JsonBackReference("livre-emprunts") 
    private Livre livre; 

    // RELATION CRITIQUE: Adherent
    // L'adherent est ignoré ici car il est sérialisé uniquement depuis son contrôleur.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adherent_id")
    @JsonBackReference("adherent-emprunts") 
    private Adherent adherent; 

    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue; 
    private LocalDate dateRetourEffective; 
}