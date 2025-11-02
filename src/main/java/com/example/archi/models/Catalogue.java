package com.example.archi.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "catalogue")
public class Catalogue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "catalogue_id")
    private List<Voiture> voitures;

    // Constructeur
    public Catalogue() {
    }

    public Catalogue(String nom, List<Voiture> voitures) {
        this.nom = nom;
        this.voitures = voitures;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Voiture> getVoitures() {
        return voitures;
    }

    public void setVoitures(List<Voiture> voitures) {
        this.voitures = voitures;
    }

    @Override
    public String toString() {
        return "Catalogue{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", voitures=" + voitures +
                '}';
    }
}
