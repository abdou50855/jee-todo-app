package com.todo.services.interfaces;

import com.todo.entities.Utilisateur;
import java.util.List;
import java.util.Optional;

public interface IUtilisateurService {
    Utilisateur save(Utilisateur utilisateur);
    Optional<Utilisateur> findById(Long id);
    Optional<Utilisateur> findByEmail(String email);
    List<Utilisateur> findAll();
    void deleteById(Long id);
    boolean existsByEmail(String email);
}