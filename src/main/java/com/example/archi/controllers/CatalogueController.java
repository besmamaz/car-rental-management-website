package com.example.archi.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.archi.models.Catalogue;
import com.example.archi.models.Voiture;
import com.example.archi.services.CatalogueService;

@Controller
public class CatalogueController {

    @Autowired
    private CatalogueService catalogueService;

    // Display the car catalogue
    @GetMapping("/catalogue")
    public String showCatalogue(Model model) {
        // Fetch all cars from the catalogue service
        model.addAttribute("voitures", catalogueService.getAllVoitures());
        return "client-dashboard";  // Return catalogue view
    }

    // Display details of a specific car by ID
    @GetMapping("/catalogue/voitures/{id}")
    public String showCarDetails(@PathVariable Long id, Model model) {
        // Fetch the car by ID
        Voiture voiture = catalogueService.getVoitureById(id).orElse(null);
        if (voiture != null) {
            model.addAttribute("voiture", voiture);
            model.addAttribute("options", voiture.getOptions());  // If options are associated with the car
        }
        return "voiture-details";  // Return the car details view
    }
    public CatalogueController(CatalogueService catalogueService) {
        this.catalogueService = catalogueService;
    }

    @PostMapping("/catalogue/create")
    public String createCatalogue(@RequestParam String nom) {
        Catalogue catalogue = new Catalogue();
        catalogue.setNom(nom);
        catalogueService.addCatalogue(catalogue);
        return "redirect:/admin-dashboard";
    }
}
