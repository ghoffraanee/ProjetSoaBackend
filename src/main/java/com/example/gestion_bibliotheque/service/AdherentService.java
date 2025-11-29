package com.example.gestion_bibliotheque.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.gestion_bibliotheque.model.Adherent;
import com.example.gestion_bibliotheque.repository.AdherentRepository;

@Service
public class AdherentService {

    @Autowired
    private AdherentRepository adherentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; 

    /**
     * Enregistre un nouvel adhérent (hache le mot de passe et attribue le rôle ADHERENT par défaut).
     */
    @Transactional
    public Adherent inscrireAdherent(Adherent adherent) {
        // Hachage du mot de passe
        adherent.setMotDePasse(passwordEncoder.encode(adherent.getMotDePasse()));
        
        // Attribution du rôle par défaut si non spécifié
        if (adherent.getRole() == null || adherent.getRole().isEmpty() || adherent.getRole().equals("ADHERENT")) {
             // Utilisation du rôle standard Spring Security ROLE_ADHERENT
             adherent.setRole("ROLE_ADHERENT");
        } else if (adherent.getRole().equals("ADMIN")) {
             // Utilisation du rôle standard Spring Security ROLE_ADMIN
             adherent.setRole("ROLE_ADMIN");
        }
        
        return adherentRepository.save(adherent);
    }

    /**
     * Récupère tous les adhérents avec le rôle 'ROLE_ADHERENT' 
     * (utilisé par l'Admin pour exclure son propre compte et les autres Admins).
     */
    public List<Adherent> getAllAdherents() {
        // Le repository doit implémenter List<Adherent> findByRoleNot(String role);
        return adherentRepository.findByRoleNot("ROLE_ADMIN");
    }

    /**
     * Récupère un adhérent par son ID.
     * @param id L'ID de l'adhérent.
     * @return L'adhérent trouvé.
     * @throws ResponseStatusException 404 si non trouvé.
     */
    public Adherent getAdherentById(Long id) {
        return adherentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Adhérent non trouvé avec l'ID: " + id));
    }

    /**
     * NOUVEAU: Supprime un adhérent par son ID.
     * @param id L'ID de l'adhérent à supprimer.
     * @throws ResponseStatusException 404 si non trouvé.
     */
    @Transactional
    public void deleteAdherent(Long id) {
        // Vérifie si l'adhérent existe avant de tenter la suppression
        if (!adherentRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Adhérent non trouvé avec l'ID: " + id);
        }
        adherentRepository.deleteById(id);
    }
}