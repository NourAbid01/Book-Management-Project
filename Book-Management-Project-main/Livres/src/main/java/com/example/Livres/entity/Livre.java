package com.example.Livres.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Livre {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String titre;
	    private String auteur;
	    private String isbn;
	    private String genre;
	    private boolean disponible;
	    
	    
	    
		public Livre() {
			super();
		}
		public Livre(Long id, String titre, String auteur, String isbn, String genre, boolean disponible) {
			super();
			this.id = id;
			this.titre = titre;
			this.auteur = auteur;
			this.isbn = isbn;
			this.genre = genre;
			this.disponible = disponible;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getTitre() {
			return titre;
		}
		public void setTitre(String titre) {
			this.titre = titre;
		}
		public String getAuteur() {
			return auteur;
		}
		public void setAuteur(String auteur) {
			this.auteur = auteur;
		}
		public String getIsbn() {
			return isbn;
		}
		public void setIsbn(String isbn) {
			this.isbn = isbn;
		}
		public String getGenre() {
			return genre;
		}
		public void setGenre(String genre) {
			this.genre = genre;
		}
		public boolean isDisponible() {
			return disponible;
		}
		public void setDisponible(boolean disponible) {
			this.disponible = disponible;
		}
	    
	    
	    
}
