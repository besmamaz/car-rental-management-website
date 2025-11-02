package com.example.archi.repositories;

import com.example.archi.models.SeanceTest; // Keep SeanceTest model reference
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface StatisticsRepository extends JpaRepository<SeanceTest, Long> { 

    List<SeanceTest> findByStatusTest(String status);

    List<SeanceTest> findByDateTestBetween(Date startDate, Date endDate);
}
