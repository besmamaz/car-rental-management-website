package com.example.archi.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.archi.models.SeanceTest;
import com.example.archi.services.FormReservationTestService;

@Controller
public class ReservationSuccessController {

    @Autowired
    private FormReservationTestService formReservationTestService;

    @GetMapping("/reservation-success/{idTest}")
    public String showReservationSuccess(@PathVariable Long idTest, Model model) {
        SeanceTest seanceTest = formReservationTestService.getSeanceTestById(idTest);
        if (seanceTest == null) {
            return "error"; // Page d'erreur si la réservation n'existe pas
        }

        model.addAttribute("seanceTest", seanceTest);
        return "reservation-success"; // Page Thymeleaf pour la facture
    }
}
