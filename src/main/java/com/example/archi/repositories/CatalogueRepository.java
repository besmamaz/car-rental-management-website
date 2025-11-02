package com.example.archi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.archi.models.Catalogue;

public interface CatalogueRepository extends JpaRepository<Catalogue, Long> {
    // Cette interface fournit automatiquement des méthodes CRUD, y compris
    // findAll()
}
