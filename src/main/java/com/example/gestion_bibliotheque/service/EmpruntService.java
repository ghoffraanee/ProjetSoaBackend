package com.example.gestion_bibliotheque.service;

import com.example.gestion_bibliotheque.model.Adherent;
import com.example.gestion_bibliotheque.model.Emprunt;
import com.example.gestion_bibliotheque.model.Livre;
import com.example.gestion_bibliotheque.repository.AdherentRepository;
import com.example.gestion_bibliotheque.repository.EmpruntRepository;
import com.example.gestion_bibliotheque.repository.LivreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EmpruntService {

    @Autowired
    private EmpruntRepository empruntRepository;

    @Autowired
    private AdherentRepository adherentRepository;

    @Autowired
    private LivreRepository livreRepository;

    // Méthode pour créer un emprunt
    @Transactional
    public Emprunt creerEmprunt(Long livreId, Long adherentId) {
        
        Livre livre = livreRepository.findById(livreId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Livre non trouvé."));

        Adherent adherent = adherentRepository.findById(adherentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Adhérent non trouvé."));

        if (livre.getQuantiteDisponible() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ce livre n'est plus disponible pour l'emprunt.");
        }
        
        // Création de l'Emprunt
        Emprunt emprunt = new Emprunt();
        emprunt.setLivre(livre);
        emprunt.setAdherent(adherent);
        emprunt.setDateEmprunt(LocalDate.now());

        // Mise à jour du Livre (décrémentation du stock)
        livre.setQuantiteDisponible(livre.getQuantiteDisponible() - 1);
        livreRepository.save(livre);

        // Sauvegarde de l'Emprunt
        return empruntRepository.save(emprunt);
    }
    
    // Méthode pour retourner un livre
    @Transactional
    public Emprunt retournerLivre(Long empruntId) {
        Emprunt emprunt = empruntRepository.findById(empruntId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Emprunt non trouvé."));

        if (emprunt.getDateRetourEffective() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ce livre a déjà été retourné.");
        }
        
        emprunt.setDateRetourEffective(LocalDate.now());

        Livre livre = emprunt.getLivre();
        livre.setQuantiteDisponible(livre.getQuantiteDisponible() + 1);
        livreRepository.save(livre); 

        // Initialisation forcée pour la sérialisation (évite LazyInitializationException)
        emprunt.getAdherent().getNom(); 
        emprunt.getLivre().getTitre(); 

        return empruntRepository.save(emprunt);
    }
    
    /**
     * Mis à jour : Retourne TOUS les emprunts, incluant les détails du livre et de l'adhérent.
     * @return Liste de tous les emprunts.
     */
    @Transactional
    public List<Emprunt> getAllEmprunts() {
        return empruntRepository.findAllWithLivreAndAdherent();
    }
    
    /**
     * Récupère tous les emprunts pour un adhérent spécifique.
     * @param adherentId L'ID de l'adhérent.
     * @return La liste de ses emprunts.
     */
    public List<Emprunt> getEmpruntsByAdherentId(Long adherentId) {
        return empruntRepository.findByAdherentId(adherentId);
    }
}