package com.example.archi.repositories;

import com.example.archi.models.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FormCommandeRepository extends JpaRepository<Commande, Long> {
    // JpaRepository will automatically provide the basic CRUD operations (including save)
}
