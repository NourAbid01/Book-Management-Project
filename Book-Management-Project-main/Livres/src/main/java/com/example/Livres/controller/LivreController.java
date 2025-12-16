package com.example.Livres.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import com.example.Livres.entity.Livre;
import com.example.Livres.service.LivreService;

import java.util.List;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    @Value("${me}")
    private String me;

    @Value("${global}")
    private String global;

    private final LivreService livreService;

    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping
    public List<Livre> getAll() {
        return livreService.getAllLivres();
    }

    @GetMapping("/{id}")
    public Livre getById(@PathVariable Long id) {
        return livreService.getLivreById(id);
    }

    @PostMapping
    public Livre create(@RequestBody Livre livre) {
        return livreService.createLivre(livre);
    }

    @PutMapping("/{id}")
    public Livre update(@PathVariable Long id, @RequestBody Livre livre) {
        return livreService.updateLivre(id, livre);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        livreService.deleteLivre(id);
    }

    @GetMapping("/mcirolivres")
    public String tellMe() {
        return global + " - Je suis le microservice " + me;
    }


}
