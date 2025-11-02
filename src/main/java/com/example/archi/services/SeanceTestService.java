package com.example.archi.services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.archi.models.SeanceTest;
import com.example.archi.repositories.SeanceTestRepository;

@Service
public class SeanceTestService {

    private final SeanceTestRepository seanceTestRepository;
    private final NotificationService notificationService;

    @Autowired
    public SeanceTestService(SeanceTestRepository seanceTestRepository, NotificationService notificationService) {
        this.seanceTestRepository = seanceTestRepository;
        this.notificationService = notificationService;
    }

    // Method to get all pending test sessions
    public List<SeanceTest> getPendingSeances() {
        return seanceTestRepository.findByStatusTest("pending");
    }
    public List<SeanceTest> getConfirmedSeances() {
        // Logique pour récupérer les séances avec statut "confirmed"
        return seanceTestRepository.findByStatusTest("confirmed");
    }
    public List<SeanceTest> getCanceledSeances() {
        // Logique pour récupérer les séances avec statut "canceld"
        return seanceTestRepository.findByStatusTest("canceled");
    }

    // Method to get a SeanceTest by its ID
    public SeanceTest getSeanceById(Long id) {
        Optional<SeanceTest> seance = seanceTestRepository.findById(id);
        return seance.orElse(null);  // Return null if not found
    }

    // Method to update a SeanceTest
    public void updateSeance(SeanceTest seance) {
        seanceTestRepository.save(seance);
    }

    public void updateConfirmedToCompleted() {
        try {
            List<SeanceTest> confirmedSeances = seanceTestRepository.findByStatusTest("confirmed");
    
            for (SeanceTest seance : confirmedSeances) {
                LocalDate testDate = seance.getDateTest().toInstant()
                                           .atZone(ZoneId.systemDefault())
                                           .toLocalDate();
    
                LocalDate today = LocalDate.now();
                LocalTime now = LocalTime.now();
    
                if (testDate.isAfter(today) || 
                    (testDate.isEqual(today) && 
                     seance.getTimeTest() != null && 
                     seance.getTimeTest().isAfter(now))) {
                    seance.setStatusTest("completed");
                    seanceTestRepository.save(seance);
                    System.out.println("Seance ID " + seance.getIdTest() + " marked as completed.");
                }
            }
        } catch (Exception e) {
            System.err.println("Error in updateConfirmedToCompleted: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    

@Scheduled(fixedRate = 60000) // Exécute toutes les 60 secondes (modifiable selon les besoins)
public void scheduledUpdate() {
    System.out.println("Scheduled task running...");
    updateConfirmedToCompleted();
}
   
}
