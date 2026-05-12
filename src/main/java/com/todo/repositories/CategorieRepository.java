package com.todo.repositories;

import com.todo.entities.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {

    // Trouver toutes les catégories d'un utilisateur
    List<Categorie> findByUtilisateurId(Long utilisateurId);

    // Vérifier si un utilisateur a déjà une catégorie avec ce nom
    boolean existsByNomAndUtilisateurId(String nom, Long utilisateurId);
}