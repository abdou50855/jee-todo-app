package com.todo.config;

import com.todo.entities.Utilisateur;
import com.todo.repositories.UtilisateurRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomLoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    public CustomLoginSuccessHandler() {
        super("/tache/liste");
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
            throws IOException, ServletException {

        String email = authentication.getName();
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email).orElse(null);

        if (utilisateur != null) {
            HttpSession session = request.getSession();
            session.setAttribute("utilisateurId", utilisateur.getId());
            session.setAttribute("utilisateurNom", utilisateur.getNom());
        }

        super.onAuthenticationSuccess(request, response, authentication);
    }
}
