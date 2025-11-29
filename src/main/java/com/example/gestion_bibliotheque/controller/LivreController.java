package com.example.gestion_bibliotheque.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping; // Nécessite @EnableMethodSecurity dans SecurityConfig
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion_bibliotheque.model.Livre;
import com.example.gestion_bibliotheque.service.LivreService;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    @Autowired
    private LivreService livreService;

    // --- ENDPOINTS ADMIN (CRÉATION/MODIFICATION) ---
    
    // Le rôle ADMIN est requis pour ajouter un livre (déjà défini dans SecurityConfig)
    @PostMapping
    public ResponseEntity<Livre> ajouterLivre(@RequestBody Livre livre) {
        Livre nouveauLivre = livreService.ajouterLivre(livre);
        return new ResponseEntity<>(nouveauLivre, HttpStatus.CREATED);
    }

    // Le rôle ADMIN est requis pour mettre à jour un livre
    @PutMapping("/{id}")
    public ResponseEntity<?> mettreAJourLivre(@PathVariable Long id, @RequestBody Livre livreDetails) {
        try {
            Livre livreMisAJour = livreService.mettreAJourLivre(id, livreDetails);
            return ResponseEntity.ok(livreMisAJour);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
    
    // --- ENDPOINTS CONSULTATION (ADMIN & ADHERENT) ---
    
    // Règle d'accès déjà définie dans SecurityConfig: nécessite ROLE_ADMIN ou ROLE_ADHERENT
    @GetMapping
    public ResponseEntity<List<Livre>> getAllLivres() {
        List<Livre> livres = livreService.findAll();
        return ResponseEntity.ok(livres);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Livre> getLivreById(@PathVariable Long id) {
        return livreService.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}") // <<< VÉRIFIEZ CECI
// Utilisez @PreAuthorize si vous avez ajouté l'annotation @EnableMethodSecurity dans votre config
// @PreAuthorize("hasRole('ADMIN')") 
public ResponseEntity<?> supprimerLivre(@PathVariable Long id) {
    try {
        livreService.supprimerLivre(id); // Appel au service
        return ResponseEntity.ok().body("Livre supprimé avec succès.");
        // Ou retourner ResponseEntity.noContent().build(); pour 204 No Content
    } catch (Exception e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
    }
}
}