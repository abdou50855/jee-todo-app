package com.todo.services.interfaces;

import com.todo.entities.Categorie;

import java.util.List;
import java.util.Optional;

public interface ICategorieService {

    // Créer ou mettre à jour
    Categorie save(Categorie categorie);

    // Trouver par ID
    Optional<Categorie> findById(Long id);

    // Toutes les catégories
    List<Categorie> findAll();

    // Catégories d'un utilisateur
    List<Categorie> findByUtilisateurId(Long utilisateurId);

    // Supprimer par ID
    void deleteById(Long id);

    // Vérifier si une catégorie existe déjà pour cet utilisateur
    boolean existsByNomAndUtilisateurId(String nom, Long utilisateurId);
}