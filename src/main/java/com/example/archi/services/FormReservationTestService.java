package com.example.archi.services;

import com.example.archi.models.SeanceTest;
import com.example.archi.repositories.SeanceTestRepository;
import com.example.archi.repositories.VoitureRepository;
import com.example.archi.models.Voiture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class FormReservationTestService {

    @Autowired
    private SeanceTestRepository seanceTestRepository;

    @Autowired
    private VoitureRepository voitureRepository;

  public void saveSeanceTest(SeanceTest seanceTest) {
        // Save the SeanceTest object to the database
        seanceTestRepository.save(seanceTest);
    }
    public Voiture findVoitureById(Long voitureId) {
        return voitureRepository.findById(voitureId).orElse(null);
    }

 

    public SeanceTest getSeanceTestById(Long idTest) {
        return seanceTestRepository.findById(idTest).orElse(null);
    }
}


