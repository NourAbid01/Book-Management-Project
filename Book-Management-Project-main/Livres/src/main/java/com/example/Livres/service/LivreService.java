package com.example.Livres.service;


import org.springframework.stereotype.Service;

import com.example.Livres.entity.Livre;
import com.example.Livres.repository.LivreRepository;

import java.util.List;

@Service
public class LivreService {

    private final LivreRepository livreRepository;

    public LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    public List<Livre> getAllLivres() {
        return livreRepository.findAll();
    }

    public Livre getLivreById(Long id) {
        return livreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livre introuvable"));
    }

    public Livre createLivre(Livre livre) {
        livre.setDisponible(true);
        return livreRepository.save(livre);
    }

    public Livre updateLivre(Long id, Livre updated) {
        Livre existing = getLivreById(id);
        existing.setTitre(updated.getTitre());
        existing.setAuteur(updated.getAuteur());
        existing.setGenre(updated.getGenre());
        existing.setIsbn(updated.getIsbn());
        return livreRepository.save(existing);
    }

    public void deleteLivre(Long id) {
        livreRepository.deleteById(id);
    }
}

