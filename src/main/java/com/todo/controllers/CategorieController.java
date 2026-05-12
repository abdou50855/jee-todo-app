package com.todo.controllers;

import com.todo.entities.Categorie;
import com.todo.entities.Utilisateur;
import com.todo.services.interfaces.ICategorieService;
import com.todo.services.interfaces.IUtilisateurService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorie")
public class CategorieController {

    @Autowired
    private ICategorieService categorieService;

    @Autowired
    private IUtilisateurService utilisateurService;

    @GetMapping("/liste")
    public String listCategories(HttpSession session, Model model) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) return "redirect:/utilisateur/login";
        model.addAttribute("categories", categorieService.findByUtilisateurId(utilisateurId));
        return "categorie/liste";
    }

    @GetMapping("/ajouter")
    public String showAddForm(Model model, HttpSession session) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) return "redirect:/utilisateur/login";
        model.addAttribute("categorie", new Categorie());
        return "categorie/ajouter";
    }

    @PostMapping("/ajouter")
    public String addCategorie(@ModelAttribute Categorie categorie, HttpSession session, Model model) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) return "redirect:/utilisateur/login";
        if (categorieService.existsByNomAndUtilisateurId(categorie.getNom(), utilisateurId)) {
            model.addAttribute("error", "Vous avez déjà une catégorie avec ce nom");
            return "categorie/ajouter";
        }
        Utilisateur utilisateur = utilisateurService.findById(utilisateurId).get();
        categorie.setUtilisateur(utilisateur);
        categorieService.save(categorie);
        return "redirect:/categorie/liste";
    }

    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable Long id, HttpSession session, Model model) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) return "redirect:/utilisateur/login";
        Categorie categorie = categorieService.findById(id).orElse(null);
        if (categorie == null || !categorie.getUtilisateur().getId().equals(utilisateurId))
            return "redirect:/categorie/liste";
        model.addAttribute("categorie", categorie);
        return "categorie/modifier";
    }

    @PostMapping("/modifier/{id}")
    public String updateCategorie(@PathVariable Long id, @ModelAttribute Categorie categorie, HttpSession session, Model model) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) return "redirect:/utilisateur/login";
        Categorie existing = categorieService.findById(id).orElse(null);
        if (existing == null || !existing.getUtilisateur().getId().equals(utilisateurId))
            return "redirect:/categorie/liste";
        if (!existing.getNom().equals(categorie.getNom())
                && categorieService.existsByNomAndUtilisateurId(categorie.getNom(), utilisateurId)) {
            model.addAttribute("error", "Vous avez déjà une catégorie avec ce nom");
            model.addAttribute("categorie", existing);
            return "categorie/modifier";
        }
        existing.setNom(categorie.getNom());
        categorieService.save(existing);
        return "redirect:/categorie/liste";
    }

    @GetMapping("/supprimer/{id}")
    public String deleteCategorie(@PathVariable Long id, HttpSession session) {
        Long utilisateurId = (Long) session.getAttribute("utilisateurId");
        if (utilisateurId == null) return "redirect:/utilisateur/login";
        Categorie categorie = categorieService.findById(id).orElse(null);
        if (categorie != null && categorie.getUtilisateur().getId().equals(utilisateurId))
            categorieService.deleteById(id);
        return "redirect:/categorie/liste";
    }
}
