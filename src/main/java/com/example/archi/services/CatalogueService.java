package com.example.archi.services;

import java.util.List;
import java.util.Map;  // Correct import for the repository
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.archi.models.Catalogue;
import com.example.archi.models.Voiture;
import com.example.archi.repositories.CatalogueRepository;
import com.example.archi.repositories.VoitureRepository;
@Service
public class CatalogueService {

    @Autowired
    private VoitureRepository voitureRepository;  // Inject the repository
    private final CatalogueRepository catalogueRepository;

    /**
     * Récupère toutes les voitures disponibles dans le catalogue.
     * @return Liste de toutes les voitures.
     */
    public List<Voiture> getAllVoitures() {
        return voitureRepository.findAll();  // Retrieves all cars from the database
    }
    
    /**
     * Récupère les voitures recommandées (par exemple, celles avec un prix supérieur à 50 000).
     * @return Liste des voitures recommandées.
     */
    public List<Voiture> getRecommendedVoitures() {
        return voitureRepository.findByPrixGreaterThan(50000);  // Custom query for recommended cars
    }

    public Map<String, List<Voiture>> getCatalogueVoituresGroupedByMarque(Long catalogueId) {
        Catalogue catalogue = catalogueRepository.findById(catalogueId)
                .orElseThrow(() -> new RuntimeException("Catalogue non trouvé !"));
        return catalogue.getVoitures().stream()
                .collect(Collectors.groupingBy(Voiture::getMarque)); // Groupement par marque
    }
    /**
     * Ajoute une nouvelle voiture au catalogue.
     * @param voiture L'objet Voiture à ajouter.
     * @return La voiture ajoutée.
     */
    public Voiture addVoiture(Voiture voiture) {
        return voitureRepository.save(voiture);  // Saves the new car to the database
    }

    /**
     * Supprime une voiture du catalogue en fonction de son ID.
     * @param id L'ID de la voiture à supprimer.
     * @return True si la voiture a été supprimée, False si elle n'existe pas.
     */
    public boolean deleteVoiture(Long id) {
        Optional<Voiture> voiture = voitureRepository.findById(id);
        if (voiture.isPresent()) {
            voitureRepository.deleteById(id);  // Deletes the car from the database
            return true;
        }
        return false;
    }

    /**
     * Recherche une voiture spécifique par son ID.
     * @param id L'ID de la voiture à rechercher.
     * @return Une option contenant la voiture si elle existe.
     */
    public Optional<Voiture> getVoitureById(Long id) {
        return voitureRepository.findById(id);  // Finds the car by ID
    }

    /**
     * Met à jour les informations d'une voiture existante.
     * @param id L'ID de la voiture à mettre à jour.
     * @param updatedVoiture L'objet contenant les nouvelles informations.
     * @return La voiture mise à jour, ou null si elle n'existe pas.
     */
    public Voiture updateVoiture(Long id, Voiture updatedVoiture) {
        Optional<Voiture> existingVoiture = voitureRepository.findById(id);
        if (existingVoiture.isPresent()) {
            Voiture voiture = existingVoiture.get();
            voiture.setMarque(updatedVoiture.getMarque());
            voiture.setModele(updatedVoiture.getModele());
            voiture.setPrix(updatedVoiture.getPrix());
            voiture.setDescription(updatedVoiture.getDescription());
            voiture.setImageUrl(updatedVoiture.getImageUrl());
            return voitureRepository.save(voiture);  // Updates the car and saves it back to the database
        }
        return null;  // If the car doesn't exist, return null
    }
    public CatalogueService(CatalogueRepository catalogueRepository) {
        this.catalogueRepository = catalogueRepository;
    }

    public List<Catalogue> getAllCatalogues() {
        return catalogueRepository.findAll();
    }

    public Catalogue addCatalogue(Catalogue catalogue) {
        return catalogueRepository.save(catalogue);
    }
}
