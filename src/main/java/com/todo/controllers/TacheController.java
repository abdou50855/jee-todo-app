package com.todo.controllers;

import com.todo.entities.Tache;
import com.todo.entities.Utilisateur;
import com.todo.enums.Priorite;
import com.todo.enums.Statut;
import com.todo.services.interfaces.ICategorieService;
import com.todo.services.interfaces.ITacheService;
import com.todo.services.interfaces.IUtilisateurService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tache")
public class TacheController {

    @Autowired
    private ITacheService tacheService;

    @Autowired
    private IUtilisateurService utilisateurService;

    @Autowired
    private ICategorieService categorieService;

    // Afficher la liste des tâches
    @GetMapping("/liste")
    public String listTaches(HttpSession session, Model model) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) {
            return "redirect:/utilisateur/login";
        }

        model.addAttribute("taches", tacheService.findByUtilisateurId(utilisateurId));
        model.addAttribute("statuts", Statut.values());
        model.addAttribute("priorites", Priorite.values());

        // Statistiques
        model.addAttribute("totalTaches", tacheService.countByUtilisateurId(utilisateurId));
        model.addAttribute("terminees", tacheService.countByUtilisateurIdAndStatut(utilisateurId, Statut.TERMINE));
        model.addAttribute("enCours", tacheService.countByUtilisateurIdAndStatut(utilisateurId, Statut.EN_COURS));
        model.addAttribute("aFaire", tacheService.countByUtilisateurIdAndStatut(utilisateurId, Statut.A_FAIRE));

        return "tache/liste";
    }

    // Afficher le formulaire d'ajout
    @GetMapping("/ajouter")
    public String showAddForm(HttpSession session, Model model) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) {
            return "redirect:/utilisateur/login";
        }

        model.addAttribute("tache", new Tache());
        model.addAttribute("priorites", Priorite.values());
        model.addAttribute("statuts", Statut.values());
        model.addAttribute("categories", categorieService.findByUtilisateurId(utilisateurId));

        return "tache/ajouter";
    }

    // Traiter l'ajout d'une tâche
    @PostMapping("/ajouter")
    public String addTache(@ModelAttribute Tache tache,
                           @RequestParam(required = false) Long categorieId,
                           HttpSession session) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) {
            return "redirect:/utilisateur/login";
        }

        Utilisateur utilisateur = utilisateurService.findById(utilisateurId).get();
        tache.setUtilisateur(utilisateur);

        if (categorieId != null) {
            tache.setCategorie(categorieService.findById(categorieId).orElse(null));
        }

        tacheService.save(tache);
        return "redirect:/tache/liste";
    }

    // Afficher le formulaire de modification
    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable Long id, HttpSession session, Model model) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) {
            return "redirect:/utilisateur/login";
        }

        Tache tache = tacheService.findById(id).orElse(null);
        if (tache == null || !tache.getUtilisateur().getId().equals(utilisateurId)) {
            return "redirect:/tache/liste";
        }

        model.addAttribute("tache", tache);
        model.addAttribute("priorites", Priorite.values());
        model.addAttribute("statuts", Statut.values());
        model.addAttribute("categories", categorieService.findByUtilisateurId(utilisateurId));

        return "tache/modifier";
    }

    // Traiter la modification
    @PostMapping("/modifier/{id}")
    public String updateTache(@PathVariable Long id,
                              @ModelAttribute Tache tache,
                              @RequestParam(required = false) Long categorieId,
                              HttpSession session) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) {
            return "redirect:/utilisateur/login";
        }

        Tache existingTache = tacheService.findById(id).orElse(null);
        if (existingTache == null || !existingTache.getUtilisateur().getId().equals(utilisateurId)) {
            return "redirect:/tache/liste";
        }

        existingTache.setTitre(tache.getTitre());
        existingTache.setDescription(tache.getDescription());
        existingTache.setPriorite(tache.getPriorite());
        existingTache.setDateLimite(tache.getDateLimite());
        existingTache.setStatut(tache.getStatut());

        if (categorieId != null) {
            existingTache.setCategorie(categorieService.findById(categorieId).orElse(null));
        } else {
            existingTache.setCategorie(null);
        }

        tacheService.save(existingTache);
        return "redirect:/tache/liste";
    }

    // Supprimer une tâche
    @GetMapping("/supprimer/{id}")
    public String deleteTache(@PathVariable Long id, HttpSession session) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) {
            return "redirect:/utilisateur/login";
        }

        Tache tache = tacheService.findById(id).orElse(null);
        if (tache != null && tache.getUtilisateur().getId().equals(utilisateurId)) {
            tacheService.deleteById(id);
        }

        return "redirect:/tache/liste";
    }

    // Changer le statut d'une tâche (raccourci)
    @GetMapping("/changer-statut/{id}")
    public String changeStatut(@PathVariable Long id, HttpSession session) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) {
            return "redirect:/utilisateur/login";
        }

        Tache tache = tacheService.findById(id).orElse(null);
        if (tache != null && tache.getUtilisateur().getId().equals(utilisateurId)) {
            switch (tache.getStatut()) {
                case A_FAIRE:
                    tache.setStatut(Statut.EN_COURS);
                    break;
                case EN_COURS:
                    tache.setStatut(Statut.TERMINE);
                    break;
                case TERMINE:
                    tache.setStatut(Statut.A_FAIRE);
                    break;
            }
            tacheService.save(tache);
        }

        return "redirect:/tache/liste";
    }
}