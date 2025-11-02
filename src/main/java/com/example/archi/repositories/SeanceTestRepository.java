package com.example.archi.repositories;


import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.archi.models.SeanceTest;

@Repository
public interface SeanceTestRepository extends JpaRepository<SeanceTest, Long> {
  



     // Trouver les séances avec le statut "pending"
     List<SeanceTest> findByStatusTest(String statusTest);
      @Query("SELECT st FROM SeanceTest st LEFT JOIN FETCH st.client LEFT JOIN FETCH st.voiture WHERE st.statusTest = :status")
      List<SeanceTest> findByStatusWithDetails(@Param("status") String statusTest);
      List<SeanceTest> findByDateTestBeforeAndStatusTest(Date date, String statusTest);
      
      
      


}
