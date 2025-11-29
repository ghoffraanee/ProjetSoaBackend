package com.example.gestion_bibliotheque.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.gestion_bibliotheque.model.Adherent;
import com.example.gestion_bibliotheque.repository.AdherentRepository;

@Configuration
public class DataInitializer {

    // Injection des dépendances nécessaires
    @Autowired
    private AdherentRepository adherentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Le bean CommandLineRunner s'exécute après l'initialisation de l'application
    @Bean
    public CommandLineRunner initDatabase() {
        return args -> {
            
            // 1. Vérifier si l'Admin existe déjà pour éviter la duplication
            if (adherentRepository.findByEmail("admin@biblio.com").isEmpty()) {
                
                // 2. Créer l'objet Adherent pour l'Admin
                Adherent admin = new Adherent();
                admin.setNom("Super");
                admin.setPrenom("Admin");
                admin.setEmail("admin@biblio.com"); // Email de connexion de l'Admin
                
                // 3. Hacher le mot de passe
                // MOT DE PASSE EN CLAIR : 'admin123' (CHANGEZ-LE !)
                String motDePasseHache = passwordEncoder.encode("admin123"); 
                admin.setMotDePasse(motDePasseHache);
                
                // 4. ATTRIBUER LE RÔLE D'ADMINISTRATEUR
                admin.setRole("ROLE_ADMIN"); 

                // 5. Sauvegarder dans la base de données
                adherentRepository.save(admin);
                
                System.out.println("-------------------------------------------------------");
                System.out.println("ADMIN CRÉÉ : admin@biblio.com / Mot de passe : admin123");
                System.out.println("-------------------------------------------------------");
            }
        };
    }
}
