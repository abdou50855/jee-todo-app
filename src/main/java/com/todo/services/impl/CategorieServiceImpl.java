package com.todo.services.impl;

import com.todo.entities.Categorie;
import com.todo.repositories.CategorieRepository;
import com.todo.services.interfaces.ICategorieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategorieServiceImpl implements ICategorieService {

    @Autowired
    private CategorieRepository categorieRepository;

    @Override
    public Categorie save(Categorie categorie) {
        return categorieRepository.save(categorie);
    }

    @Override
    public Optional<Categorie> findById(Long id) {
        return categorieRepository.findById(id);
    }

    @Override
    public List<Categorie> findAll() {
        return categorieRepository.findAll();
    }

    @Override
    public List<Categorie> findByUtilisateurId(Long utilisateurId) {
        return categorieRepository.findByUtilisateurId(utilisateurId);
    }

    @Override
    public void deleteById(Long id) {
        categorieRepository.deleteById(id);
    }

    @Override
    public boolean existsByNomAndUtilisateurId(String nom, Long utilisateurId) {
        return categorieRepository.existsByNomAndUtilisateurId(nom, utilisateurId);
    }
}