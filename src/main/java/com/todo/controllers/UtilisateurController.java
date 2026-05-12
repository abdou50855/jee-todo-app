package com.todo.controllers;

import com.todo.entities.Utilisateur;
import com.todo.services.interfaces.IUtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/utilisateur")
public class UtilisateurController {

    @Autowired
    private IUtilisateurService utilisateurService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Utilisateur utilisateur, Model model) {
        if (utilisateurService.existsByEmail(utilisateur.getEmail())) {
            model.addAttribute("error", "Cet email est déjà utilisé");
            return "register";
        }
        utilisateurService.save(utilisateur);
        return "redirect:/utilisateur/login";
    }

    @GetMapping("/login")
    public String showLoginForm(@RequestParam(value = "error", required = false) String error,
                                @RequestParam(value = "logout", required = false) String logout,
                                Model model) {
        if (error != null) {
            model.addAttribute("error", "Email ou mot de passe incorrect");
        }
        if (logout != null) {
            model.addAttribute("message", "Déconnexion réussie");
        }
        return "login";
    }
}