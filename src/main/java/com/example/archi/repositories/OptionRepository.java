package com.example.archi.repositories;

import com.example.archi.models.Option;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OptionRepository extends JpaRepository<Option, Long> {
    // Additional query methods (if needed) can be defined here
}
