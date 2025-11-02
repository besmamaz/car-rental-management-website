package com.example.archi.controllers;

import com.example.archi.models.Catalogue;
import com.example.archi.models.Voiture;
import com.example.archi.services.VoitureService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashSet;
import java.util.List;

import com.example.archi.services.CatalogueService;
import com.example.archi.services.OptionService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;
import com.example.archi.models.Option;

@Controller
public class VoitureController {

    private final VoitureService voitureService;

    @Autowired
    private CatalogueService catalogueService;

    @Autowired
    private OptionService optionService;
    
    public VoitureController(VoitureService voitureService) {
        this.voitureService = voitureService;
    }

    @GetMapping("/voitures")
    public String showVoitures(Model model) {
        List<Voiture> voitures = voitureService.getAllVoitures();
        model.addAttribute("voitures", voitures);
        return "voitures"; // Assurez-vous que 'voitures.html' existe dans le dossier templates
    }

    @GetMapping("/voitures/{id}")
    public String showVoitureDetails(@PathVariable Long id, Model model) {
        Voiture voiture = voitureService.getVoitureById(id);
        if (voiture != null) {
            model.addAttribute("voiture", voiture);
            model.addAttribute("options", voiture.getOptions()); // Fetch options
        } else {
            // Redirige vers la liste des voitures si la voiture n'est pas trouvée
            model.addAttribute("error", "Voiture introuvable!");
            return "redirect:/voitures"; // Redirige vers la page des voitures
        }
        return "voiture-details"; // HTML file for voiture details
    }

    
    @GetMapping("/voiture-list")
    public String getAllVoitures(Model model) {
        List<Voiture> voitures = voitureService.getAllVoitures();
        model.addAttribute("voitures", voitures);
        return "voiture-list";
    }

    @GetMapping("/voiture/create")
    public String showVoitureForm(Model model) {
        List<Catalogue> catalogues = catalogueService.getAllCatalogues();
        List<Option> allOptions = optionService.getAllOptions();

        Voiture voiture = new Voiture();  // Create a new Voiture object for the form

        model.addAttribute("voiture", voiture);  // Add the Voiture object to the model
        model.addAttribute("catalogues", catalogues);
        model.addAttribute("allOptions", allOptions);  // Add the options to the model
        return "create-voiture";  // This will use the "create-voiture.html" template
    }

    @PostMapping("/voiture/create")
    public String createVoiture(@ModelAttribute Voiture voiture, @RequestParam(required = false) List<Long> options) {
        try {
            if (options != null && !options.isEmpty()) {
                // Debugging the received options list
                System.out.println("Received options: " + options);

                List<Option> selectedOptions = optionService.getOptionsByIds(options);
                voiture.setOptions(new HashSet<>(selectedOptions));  // Set the options for the Voiture
            }

            voitureService.addVoiture(voiture);
            return "redirect:/voiture-list";
        } catch (Exception e) {
            System.out.println("Exception occurred while creating voiture: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/voitures?error=true";
        }
    }


    @GetMapping("/voiture/update/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        Voiture voiture = voitureService.getVoitureById(id);
        if (voiture != null) {
            model.addAttribute("voiture", voiture);
            List<Catalogue> catalogues = catalogueService.getAllCatalogues();
            model.addAttribute("catalogues", catalogues);
            return "update-voiture";  // A view with the update form
        }
        return "redirect:/voitures";
    }

    @PostMapping("/voiture/update/{id}")
    public String updateVoiture(@PathVariable Long id, @ModelAttribute Voiture voiture) {
        Voiture updatedVoiture = voitureService.updateVoiture(id, voiture);
        if (updatedVoiture != null) {
            return "redirect:/voiture-list";  // Redirect to the list of cars after successful update
        }
        return "redirect:/voitures?error=true";  // Handle the error if the voiture wasn't found
    }
    
        @PostMapping("/voiture/delete/{id}")
        public String deleteVoiture(@PathVariable Long id) {
            boolean deleted = voitureService.deleteVoiture(id);
            if (deleted) {
                return"redirect:/voiture-list";  // Redirect to the list after deletion
            }
            return "redirect:/voitures?error=true";  // In case of an error (e.g., Voiture not found)
        }

}

