package com.example.archi.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.archi.models.SeanceTest;
import com.example.archi.services.NotificationService;
import com.example.archi.services.SeanceTestService;

@Controller
public class SeanceTestController {

    @Autowired
    private SeanceTestService seanceTestService;

    @Autowired
    private NotificationService notificationService;

    // Action pour confirmer une séance de test
    @PostMapping("/seance/confirm")
    public String confirmSeance(@RequestParam("seanceId") Long seanceId, RedirectAttributes redirectAttributes) {
        // Récupérez la séance de test
        SeanceTest seance = seanceTestService.getSeanceById(seanceId);

        if (seance != null) {
            // Mettez à jour le statut de la séance
            seance.setStatusTest("Confirmed");  // Utilisez setStatusTest au lieu de setStatus
            seanceTestService.updateSeance(seance);

            // Envoyer un message de confirmation au client
            notificationService.sendConfirmationMessage(seance);

            // Ajouter un message de confirmation pour l'administrateur
            redirectAttributes.addFlashAttribute("message", "La séance de test a été confirmée avec succès !");
        } else {
            redirectAttributes.addFlashAttribute("error", "Séance introuvable !");
        }

        // Redirection vers le tableau de bord
        return "redirect:/test-dashboard";
    }

    // Action pour annuler une séance de test
    @PostMapping("/seance/cancel")
    public String cancelSeance(@RequestParam("seanceId") Long seanceId, RedirectAttributes redirectAttributes) {
        SeanceTest seance = seanceTestService.getSeanceById(seanceId);

        if (seance != null) {
            // Mettez à jour le statut de la séance
            seance.setStatusTest("canceled");  // Utilisez setStatusTest au lieu de setStatus
            seanceTestService.updateSeance(seance);

            // Envoyer un message d'annulation au client
            notificationService.sendCancellationMessage(seance);

            // Ajouter un message de confirmation pour l'administrateur
            redirectAttributes.addFlashAttribute("message", "La séance de test a été annulée.");
        } else {
            redirectAttributes.addFlashAttribute("error", "Séance introuvable !");
        }

        return "redirect:/test-dashboard";
    }
    @PostMapping("/seance/completed")
    public String completedSeance(@RequestParam("seanceId") Long seanceId, RedirectAttributes redirectAttributes) {
        // Récupérez la séance de test
        SeanceTest seance = seanceTestService.getSeanceById(seanceId);

        if (seance != null) {
            // Mettez à jour le statut de la séance
            seance.setStatusTest("completed");  // Utilisez setStatusTest au lieu de setStatus
            seanceTestService.updateSeance(seance);

            // Envoyer un message de confirmation au client
            notificationService.sendConfirmationMessage(seance);

            // Ajouter un message de confirmation pour l'administrateur
            redirectAttributes.addFlashAttribute("message", "La séance de test a été effectuee avec succès !");
        } else {
            redirectAttributes.addFlashAttribute("error", "Séance introuvable !");
        }

        // Redirection vers le tableau de bord
        return "redirect:/test-dashboard";
    }
    @PostMapping("/seance/cancelcompleted")
    public String cancelcompletedSeance(@RequestParam("seanceId") Long seanceId, RedirectAttributes redirectAttributes) {
        SeanceTest seance = seanceTestService.getSeanceById(seanceId);

        if (seance != null) {
            // Mettez à jour le statut de la séance
            seance.setStatusTest("canceled");  // Utilisez setStatusTest au lieu de setStatus
            seanceTestService.updateSeance(seance);

            // Envoyer un message d'annulation au client
            notificationService.sendCancellationMessage(seance);

            // Ajouter un message de confirmation pour l'administrateur
            redirectAttributes.addFlashAttribute("message", "La séance de test a été annulée.");
        } else {
            redirectAttributes.addFlashAttribute("error", "Séance introuvable !");
        }

        return "redirect:/test-dashboard";
    }
}
