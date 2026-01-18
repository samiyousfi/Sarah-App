package com.example.Sarah.BB.app.Service;

import com.example.Sarah.BB.app.Model.Inscription;
import com.example.Sarah.BB.app.repository.Iinscription;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InscriptionService {
    @Autowired
    private Iinscription inscriptionRepository;

    // Récupérer toutes les inscriptions
    public List<Inscription> getAllInscriptions() {
        return inscriptionRepository.findAll();
    }

    // Récupérer une inscription par ID
    public Inscription getInscriptionById(int id) {
        Optional<Inscription> inscription = inscriptionRepository.findById(id);
        return inscription.orElse(null);
    }

    // Sauvegarder ou mettre à jour une inscription
    public Inscription saveInscription(Inscription inscription) {
        return inscriptionRepository.save(inscription);
    }

    // Supprimer une inscription
    public void deleteInscription(int id) {
        inscriptionRepository.deleteById(id);
    }

    // Récupérer les inscriptions par statut
    public List<Inscription> getInscriptionsByStatut(String statut) {
        return inscriptionRepository.findByStatut(statut);
    }

    // Vérifier si une inscription existe par matricule
    public boolean existsByMatt(String matt) {
        return inscriptionRepository.existsByMatt(matt);
    }

}
