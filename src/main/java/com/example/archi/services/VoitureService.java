package com.example.archi.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.archi.models.Catalogue;
import com.example.archi.models.Voiture;
import com.example.archi.repositories.CatalogueRepository;
import com.example.archi.repositories.VoitureRepository;

@Service
public class VoitureService {

    private final VoitureRepository voitureRepository;
    private final CatalogueRepository catalogueRepository;
   
    public VoitureService(VoitureRepository voitureRepository, CatalogueRepository catalogueRepository) {
        this.voitureRepository = voitureRepository;
        this.catalogueRepository = catalogueRepository;
    }
    

    public List<Voiture> getAllVoitures() {
        return voitureRepository.findAll();
    }

    public Voiture getVoitureById(Long id) {
        Optional<Voiture> voiture = voitureRepository.findById(id);
        return voiture.orElse(null);  // Si la voiture n'est pas trouvée, retourne null
    }

    public Voiture addVoiture(Voiture voiture) {
        return voitureRepository.save(voiture); // Save the Voiture to the database
    }

  public boolean deleteVoiture(Long id) {
        if (voitureRepository.existsById(id)) {
            voitureRepository.deleteById(id);
            return true;
        }
        return false;  // If the Voiture with the provided ID doesn't exist
    }
    public Voiture updateVoiture(Long id, Voiture updatedVoiture) {
        // Find the existing Voiture by ID
        Optional<Voiture> existingVoitureOpt = voitureRepository.findById(id);

        if (existingVoitureOpt.isPresent()) {
            Voiture existingVoiture = existingVoitureOpt.get();

            // Update the fields
            existingVoiture.setMarque(updatedVoiture.getMarque());
            existingVoiture.setModele(updatedVoiture.getModele());
            existingVoiture.setPrix(updatedVoiture.getPrix());
            existingVoiture.setDescription(updatedVoiture.getDescription());
            existingVoiture.setImageUrl(updatedVoiture.getImageUrl());

            // Handle the catalogue association
            if (updatedVoiture.getCatalogue() != null && updatedVoiture.getCatalogue().getId() != null) {
                Optional<Catalogue> catalogueOpt = catalogueRepository.findById(updatedVoiture.getCatalogue().getId());
                if (catalogueOpt.isPresent()) {
                    existingVoiture.setCatalogue(catalogueOpt.get());
                } else {
                    throw new IllegalArgumentException("Catalogue with ID " + updatedVoiture.getCatalogue().getId() + " does not exist");
                }
            }

            // Save and return the updated Voiture
            return voitureRepository.save(existingVoiture);
        } else {
            throw new IllegalArgumentException("Voiture with ID " + id + " does not exist");
        }
    }
}
