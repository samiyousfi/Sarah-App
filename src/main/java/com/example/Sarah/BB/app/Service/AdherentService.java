package com.example.Sarah.BB.app.Service;

import com.example.Sarah.BB.app.Model.Adherent;
import com.example.Sarah.BB.app.repository.Iadherent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class AdherentService {
    @Autowired
    private Iadherent adherentRepository;

    // Récupérer tous les adhérents
    public List<Adherent> getAllAdherents() {
        return adherentRepository.findAll();
    }

    // Récupérer un adhérent par ID
    public Adherent getAdherentById(int id) {
        Optional<Adherent> adherent = adherentRepository.findById(id);
        return adherent.orElse(null);
    }

    // Sauvegarder ou mettre à jour un adhérent
    public Adherent saveAdherent(Adherent adherent) {
        return adherentRepository.save(adherent);
    }

    // Supprimer un adhérent
    public void deleteAdherent(int id) {
        adherentRepository.deleteById(id);
    }

    // Vérifier si un adhérent existe par matricule
    public boolean existsByMatt(String matt) {
        return adherentRepository.existsByMatt(matt);
    }
}
