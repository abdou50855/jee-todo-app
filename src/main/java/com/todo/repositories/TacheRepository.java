package com.todo.repositories;

import com.todo.entities.Tache;
import com.todo.enums.Priorite;
import com.todo.enums.Statut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TacheRepository extends JpaRepository<Tache, Long> {

    // Trouver les tâches d'un utilisateur
    List<Tache> findByUtilisateurId(Long utilisateurId);

    // Trouver les tâches d'une catégorie
    List<Tache> findByCategorieId(Long categorieId);

    // Trouver les tâches par statut
    List<Tache> findByStatut(Statut statut);

    // Trouver les tâches par priorité
    List<Tache> findByPriorite(Priorite priorite);

    // Trouver les tâches d'un utilisateur par statut
    List<Tache> findByUtilisateurIdAndStatut(Long utilisateurId, Statut statut);

    // Trouver les tâches d'un utilisateur par priorité
    List<Tache> findByUtilisateurIdAndPriorite(Long utilisateurId, Priorite priorite);

    // Trouver les tâches avec date limite avant une certaine date
    List<Tache> findByDateLimiteBefore(LocalDate date);

    // Compter les tâches d'un utilisateur
    long countByUtilisateurId(Long utilisateurId);

    // Compter les tâches d'un utilisateur par statut
    long countByUtilisateurIdAndStatut(Long utilisateurId, Statut statut);
}