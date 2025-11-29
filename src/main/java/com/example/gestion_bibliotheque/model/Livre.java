package com.example.gestion_bibliotheque.model;

import java.util.List; // Importation essentielle

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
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
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String auteur;
    private String isbn;
    private Integer anneePublication;
    private Integer quantiteDisponible;

    // RELATION : Historique des emprunts
    // Utilise @JsonManagedReference pour permettre la sérialisation de ce côté (le côté parent)
    @OneToMany(mappedBy = "livre", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("livre-emprunts") 
    private List<Emprunt> emprunts;
}