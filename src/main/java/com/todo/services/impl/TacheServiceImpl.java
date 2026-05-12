package com.todo.services.impl;

import com.todo.entities.Tache;
import com.todo.enums.Priorite;
import com.todo.enums.Statut;
import com.todo.repositories.TacheRepository;
import com.todo.services.interfaces.ITacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TacheServiceImpl implements ITacheService {

    @Autowired
    private TacheRepository tacheRepository;

    @Override
    public Tache save(Tache tache) {
        return tacheRepository.save(tache);
    }

    @Override
    public Optional<Tache> findById(Long id) {
        return tacheRepository.findById(id);
    }

    @Override
    public List<Tache> findAll() {
        return tacheRepository.findAll();
    }

    @Override
    public List<Tache> findByUtilisateurId(Long utilisateurId) {
        return tacheRepository.findByUtilisateurId(utilisateurId);
    }

    @Override
    public List<Tache> findByCategorieId(Long categorieId) {
        return tacheRepository.findByCategorieId(categorieId);
    }

    @Override
    public List<Tache> findByStatut(Statut statut) {
        return tacheRepository.findByStatut(statut);
    }

    @Override
    public List<Tache> findByPriorite(Priorite priorite) {
        return tacheRepository.findByPriorite(priorite);
    }

    @Override
    public List<Tache> findByUtilisateurIdAndStatut(Long utilisateurId, Statut statut) {
        return tacheRepository.findByUtilisateurIdAndStatut(utilisateurId, statut);
    }

    @Override
    public List<Tache> findByUtilisateurIdAndPriorite(Long utilisateurId, Priorite priorite) {
        return tacheRepository.findByUtilisateurIdAndPriorite(utilisateurId, priorite);
    }

    @Override
    public List<Tache> findByDateLimiteBefore(LocalDate date) {
        return tacheRepository.findByDateLimiteBefore(date);
    }

    @Override
    public void deleteById(Long id) {
        tacheRepository.deleteById(id);
    }

    @Override
    public long countByUtilisateurId(Long utilisateurId) {
        return tacheRepository.countByUtilisateurId(utilisateurId);
    }

    @Override
    public long countByUtilisateurIdAndStatut(Long utilisateurId, Statut statut) {
        return tacheRepository.countByUtilisateurIdAndStatut(utilisateurId, statut);
    }
}