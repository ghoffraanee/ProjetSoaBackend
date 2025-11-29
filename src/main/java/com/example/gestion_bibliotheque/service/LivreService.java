package com.example.gestion_bibliotheque.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.gestion_bibliotheque.model.Livre;
import com.example.gestion_bibliotheque.repository.LivreRepository;

@Service
public class LivreService {

    @Autowired
    private LivreRepository livreRepository;

    // --- Opérations CRUD ---

    /**
     * Crée un nouveau livre (Réservé aux ADMINS).
     */
    public Livre ajouterLivre(Livre livre) {
        // Logique métier (ex: vérifier l'ISBN non utilisé, initialiser la quantité)
        if (livre.getQuantiteDisponible() == null) {
            livre.setQuantiteDisponible(0);
        }
        return livreRepository.save(livre);
    }

    /**
     * Récupère tous les livres (Accessible à tous les utilisateurs connectés).
     */
    public List<Livre> findAll() {
        return livreRepository.findAll();
    }

    /**
     * Récupère un livre par ID (Accessible à tous les utilisateurs connectés).
     */
    public Optional<Livre> findById(Long id) {
        return livreRepository.findById(id);
    }

    /**
     * Met à jour un livre (Réservé aux ADMINS).
     */
    public Livre mettreAJourLivre(Long id, Livre detailsLivre) throws Exception {
        Livre livre = livreRepository.findById(id)
                .orElseThrow(() -> new Exception("Livre non trouvé avec l'id : " + id));

        livre.setTitre(detailsLivre.getTitre());
        livre.setAuteur(detailsLivre.getAuteur());
        livre.setIsbn(detailsLivre.getIsbn());
        // Mise à jour de la quantité disponible (important)
        livre.setQuantiteDisponible(detailsLivre.getQuantiteDisponible()); 
        
        return livreRepository.save(livre);
    }

    /**
     * Supprime un livre (Réservé aux ADMINS).
     */
    public void supprimerLivre(Long id) throws Exception {
        if (!livreRepository.existsById(id)) {
            throw new Exception("Livre non trouvé avec l'id : " + id);
        }
        livreRepository.deleteById(id);
    }
}
