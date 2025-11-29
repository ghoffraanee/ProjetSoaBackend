package com.example.gestion_bibliotheque.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gestion_bibliotheque.model.Adherent;
import com.example.gestion_bibliotheque.service.AdherentService;

@RestController
@RequestMapping("/api/adherents")
public class AdherentController {

    @Autowired
    private AdherentService adherentService;

    /**
     * Endpoint d'inscription (public, ne nécessite pas d'authentification)
     * POST /api/adherents/inscription
     * @param adherent Les détails du nouvel utilisateur.
     * @return L'adhérent créé.
     */
    @PostMapping("/inscription") 
    public ResponseEntity<Adherent> inscription(@RequestBody Adherent adherent) {
        Adherent nouvelAdherent = adherentService.inscrireAdherent(adherent); 
        return new ResponseEntity<>(nouvelAdherent, HttpStatus.CREATED);
    }

    /**
     * Endpoint pour récupérer tous les adhérents (pour l'administration)
     * GET /api/adherents
     * Cette route est restreinte au rôle ADMIN dans SecurityConfig.
     */
    @GetMapping
    public ResponseEntity<List<Adherent>> getAllAdherents() {
        List<Adherent> adherents = adherentService.getAllAdherents();
        return ResponseEntity.ok(adherents);
    }

    /**
     * Endpoint pour récupérer un adhérent par ID
     * GET /api/adherents/{id}
     * (Accessible par l'utilisateur lui-même ou par l'Admin)
     */
    @GetMapping("/{id}")
    public ResponseEntity<Adherent> getAdherentById(@PathVariable Long id) {
        Adherent adherent = adherentService.getAdherentById(id);
        return ResponseEntity.ok(adherent);
    }

    /**
     * NOUVEAU: Endpoint pour supprimer un adhérent.
     * DELETE /api/adherents/{id}
     * Cette route sera restreinte au rôle ADMIN.
     * @param id L'ID de l'adhérent à supprimer.
     * @return Réponse vide avec le statut 204 (No Content).
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAdherent(@PathVariable Long id) {
        adherentService.deleteAdherent(id);
        // 204 No Content est la réponse standard pour une suppression réussie
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}