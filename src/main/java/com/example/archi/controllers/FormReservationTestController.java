package com.example.archi.controllers;

import com.example.archi.models.SeanceTest;
import com.example.archi.models.User;
import com.example.archi.models.Voiture;
import com.example.archi.services.FormReservationTestService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;




@Controller
@RequestMapping("/effectuer-reservation")
public class FormReservationTestController {

    @Autowired
    private FormReservationTestService formReservationTestService;

    @GetMapping("/{voitureId}")
    public String showReservationForm(@PathVariable Long voitureId, Model model) {
        // Vérifie si l'utilisateur est authentifié
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal() instanceof String) {
            return "redirect:/login";
        }

        // Récupère l'utilisateur connecté
        User user = (User) authentication.getPrincipal();
        System.out.println("User ID: " + user.getId());

        // Récupère la voiture demandée
        Voiture voiture = formReservationTestService.findVoitureById(voitureId);
        if (voiture == null) {
            return "error"; // Page d'erreur si la voiture n'existe pas
        }

        // Prépare les données pour le formulaire
        SeanceTest seanceTest = new SeanceTest();
        seanceTest.setClient(user);
        seanceTest.setVoiture(voiture);

        model.addAttribute("seanceTest", seanceTest);

        return "effectuer-reservation"; // Page Thymeleaf
    }

    @PostMapping
    public String submitReservation(@Valid @ModelAttribute SeanceTest seanceTest, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "effectuer-reservation";
        }
        System.out.println("SeanceTest being saved: " + seanceTest); System.out.println("Client: " + seanceTest.getClient()); System.out.println("Voiture: " + seanceTest.getVoiture()); System.out.println("Date: " + seanceTest.getDateTest()); System.out.println("Time: " + seanceTest.getTimeTest());

        formReservationTestService.saveSeanceTest(seanceTest);

        model.addAttribute("seanceTest", seanceTest);

        return "redirect:/reservation-success/" + seanceTest.getIdTest();  // Redirection vers la page de succès avec l'ID de la réservation
    }
    
    
}
