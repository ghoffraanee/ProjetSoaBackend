package com.example.gestion_bibliotheque.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion_bibliotheque.model.Adherent;
import com.example.gestion_bibliotheque.model.Emprunt;
import com.example.gestion_bibliotheque.service.EmpruntService;

@RestController
@RequestMapping("/api/emprunts")
public class EmpruntController {

    @Autowired
    private EmpruntService empruntService;

    // Endpoint pour emprunter un livre
    @PostMapping("/emprunter/{livreId}")
    public ResponseEntity<Emprunt> emprunter(@PathVariable Long livreId, @AuthenticationPrincipal UserDetails userDetails) {
        Adherent adherent = (Adherent) userDetails; 
        
        Emprunt nouvelEmprunt = empruntService.creerEmprunt(livreId, adherent.getId());
        return new ResponseEntity<>(nouvelEmprunt, HttpStatus.CREATED);
    }
    
    // Endpoint pour retourner un livre
    @PutMapping("/retourner/{empruntId}")
    public ResponseEntity<Emprunt> retourner(@PathVariable Long empruntId) {
        // NOTE: On pourrait ajouter ici une vérification que l'utilisateur est bien l'emprunteur ou un ADMIN
        Emprunt empruntMisAJour = empruntService.retournerLivre(empruntId);
        return new ResponseEntity<>(empruntMisAJour, HttpStatus.OK);
    }
    
    /**
     * Mise à jour de l'Endpoint GET : Affiche TOUS les emprunts si l'utilisateur est ADMIN, 
     * sinon affiche SES emprunts personnels.
     * GET /api/emprunts
     */
    @GetMapping
    public ResponseEntity<List<Emprunt>> getEmprunts(@AuthenticationPrincipal UserDetails userDetails) {
        Adherent adherent = (Adherent) userDetails;
        List<Emprunt> emprunts;
        
        // Vérifie si l'utilisateur a le rôle 'ADMIN'
        boolean isAdmin = adherent.getAuthorities().stream()
                            .anyMatch(a -> a.getAuthority().equals("ADMIN"));

        if (isAdmin) {
            // ADMIN : récupère tous les emprunts via la méthode getAllEmprunts du service
            emprunts = empruntService.getAllEmprunts();
        } else {
            // ADHERENT : utilise le filtre par ID
            emprunts = empruntService.getEmpruntsByAdherentId(adherent.getId());
        }
        
        return ResponseEntity.ok(emprunts);
    }
}