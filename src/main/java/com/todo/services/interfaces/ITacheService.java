package com.todo.services.interfaces;

import com.todo.entities.Tache;
import com.todo.enums.Priorite;
import com.todo.enums.Statut;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ITacheService {

    // Créer ou mettre à jour
    Tache save(Tache tache);

    // Trouver par ID
    Optional<Tache> findById(Long id);

    // Toutes les tâches
    List<Tache> findAll();

    // Tâches d'un utilisateur
    List<Tache> findByUtilisateurId(Long utilisateurId);

    // Tâches d'une catégorie
    List<Tache> findByCategorieId(Long categorieId);

    // Tâches par statut
    List<Tache> findByStatut(Statut statut);

    // Tâches par priorité
    List<Tache> findByPriorite(Priorite priorite);

    // Tâches d'un utilisateur par statut
    List<Tache> findByUtilisateurIdAndStatut(Long utilisateurId, Statut statut);

    // Tâches d'un utilisateur par priorité
    List<Tache> findByUtilisateurIdAndPriorite(Long utilisateurId, Priorite priorite);

    // Tâches avec date limite avant une date
    List<Tache> findByDateLimiteBefore(LocalDate date);

    // Supprimer par ID
    void deleteById(Long id);

    // Compter les tâches d'un utilisateur
    long countByUtilisateurId(Long utilisateurId);

    // Compter les tâches d'un utilisateur par statut
    long countByUtilisateurIdAndStatut(Long utilisateurId, Statut statut);
}