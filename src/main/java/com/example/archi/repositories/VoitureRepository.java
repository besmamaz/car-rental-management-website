package com.example.archi.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.archi.models.Voiture;

public interface VoitureRepository extends JpaRepository<Voiture, Long> {
    List<Voiture> findByPrixLessThan(Double prixMax);
    List<Voiture> findByPrixGreaterThan(double prix);
    List<Voiture> findAll();
    List<Voiture> findByMarqueIgnoreCase(String marque); 
}
