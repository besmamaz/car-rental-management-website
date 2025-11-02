package com.example.archi.repositories;


import com.example.archi.models.SeanceTest;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FormReservationTestRepository extends JpaRepository<SeanceTest, Long> {
    // You can add custom query methods here if needed
}
