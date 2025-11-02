package com.example.archi.repositories;

import com.example.archi.models.DetailsCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetailsCommandeRepository extends JpaRepository<DetailsCommande, Long> {
    // You can add custom queries here if needed
}
