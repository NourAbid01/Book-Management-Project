package com.example.Livres.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Livres.entity.Livre;

public interface LivreRepository extends JpaRepository<Livre, Long>{
	
	 List<Livre> findByTitreContainingIgnoreCase(String titre);
	 List<Livre> findByAuteurContainingIgnoreCase(String auteur);

}
