package com.example.Sarah.BB.app.Controlleur;

import com.example.Sarah.BB.app.Model.Adherent;
import com.example.Sarah.BB.app.Model.Inscription;
import com.example.Sarah.BB.app.Service.AdherentService;
import com.example.Sarah.BB.app.Service.InscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class Appsarah {
    @Autowired
    private InscriptionService inscriptionService;

    @Autowired
    private AdherentService adherentService;

    // Page d'accueil
    @GetMapping("/Sarah")
    public String accueil(Model model) {
        model.addAttribute("Erp",new Inscription());
        return "Accueil";
    }

    // Afficher la liste des inscriptions
    @GetMapping("/BbonSortie")
    public String listeInscriptions(Model model) {
        List<Inscription> inscriptions = inscriptionService.getAllInscriptions();

        // Calculer les statistiques
        long total = inscriptions.size();
        long enAttente = inscriptions.stream().filter(i -> "en-attente".equals(i.getStatut())).count();
        long valide = inscriptions.stream().filter(i -> "valide".equals(i.getStatut())).count();
        long rejete = inscriptions.stream().filter(i -> "rejete".equals(i.getStatut())).count();

        model.addAttribute("inscriptions", inscriptions);
        model.addAttribute("statTotal", total);
        model.addAttribute("statAttente", enAttente);
        model.addAttribute("statValide", valide);
        model.addAttribute("statRejete", rejete);

        return "ListeInscriptions";
    }

    // Valider une inscription et la transférer vers adhérents
    @PostMapping("/valider-inscription/{id}")
    @ResponseBody
    public String validerInscription(@PathVariable int id) {
        try {
            Inscription inscription = inscriptionService.getInscriptionById(id);

            if (inscription != null) {
                // Mettre à jour le statut de l'inscription
                inscription.setStatut("valide");
                inscriptionService.saveInscription(inscription);

                // Créer un nouvel adhérent à partir de l'inscription
                Adherent adherent = new Adherent();
                adherent.setMatt(inscription.getMatt());
                adherent.setNom$prenom(inscription.getNom$prenom());
                adherent.setDateinscription(inscription.getDateinscription());
                adherent.setNumero(inscription.getNumero());
                adherent.setEmail(inscription.getEmail());
                adherent.setStatut("adherent");

                // Vérifier si l'adhérent n'existe pas déjà
                if (!adherentService.existsByMatt(inscription.getMatt())) {
                    adherentService.saveAdherent(adherent);
                    return "success";
                } else {
                    return "exists";
                }
            }
            return "error";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    // Supprimer une inscription
    @PostMapping("/supprimer-inscription/{id}")
    @ResponseBody
    public String supprimerInscription(@PathVariable int id) {
        try {
            inscriptionService.deleteInscription(id);
            return "success";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    // Afficher la liste des adhérents
    @GetMapping("/Mision")
    public String listeAdherents(Model model) {
        List<Adherent> adherents = adherentService.getAllAdherents();

        model.addAttribute("adherents", adherents);
        model.addAttribute("totalAdherents", adherents.size());

        return "ListeAdherents";
    }

    // API pour obtenir les statistiques en temps réel
    @GetMapping("/api/stats")
    @ResponseBody
    public StatsDTO getStats() {
        List<Inscription> inscriptions = inscriptionService.getAllInscriptions();
        List<Adherent> adherents = adherentService.getAllAdherents();

        StatsDTO stats = new StatsDTO();
        stats.setTotal(inscriptions.size());
        stats.setEnAttente(inscriptions.stream().filter(i -> "en-attente".equals(i.getStatut())).count());
        stats.setValide(inscriptions.stream().filter(i -> "valide".equals(i.getStatut())).count());
        stats.setRejete(inscriptions.stream().filter(i -> "rejete".equals(i.getStatut())).count());
        stats.setTotalAdherents(adherents.size());

        return stats;
    }

    // Classe pour les statistiques
    public static class StatsDTO {
        private long total;
        private long enAttente;
        private long valide;
        private long rejete;
        private long totalAdherents;

        // Getters et Setters
        public long getTotal() { return total; }
        public void setTotal(long total) { this.total = total; }

        public long getEnAttente() { return enAttente; }
        public void setEnAttente(long enAttente) { this.enAttente = enAttente; }

        public long getValide() { return valide; }
        public void setValide(long valide) { this.valide = valide; }

        public long getRejete() { return rejete; }
        public void setRejete(long rejete) { this.rejete = rejete; }

        public long getTotalAdherents() { return totalAdherents; }
        public void setTotalAdherents(long totalAdherents) { this.totalAdherents = totalAdherents; }
    }
}
