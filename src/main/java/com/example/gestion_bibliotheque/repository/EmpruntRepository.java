package com.example.gestion_bibliotheque.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.gestion_bibliotheque.model.Emprunt;

@Repository
public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    
    // Recherche de tous les emprunts associés à un adhérent, en forçant le chargement du livre.
    @Query("SELECT e FROM Emprunt e JOIN FETCH e.livre WHERE e.adherent.id = :adherentId")
    List<Emprunt> findByAdherentId(Long adherentId);

    // NOUVEAU : Récupère TOUS les emprunts en forçant le chargement du livre et de l'adhérent.
    @Query("SELECT e FROM Emprunt e JOIN FETCH e.livre JOIN FETCH e.adherent")
    List<Emprunt> findAllWithLivreAndAdherent();
}