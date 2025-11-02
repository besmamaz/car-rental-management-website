package com.example.archi.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.archi.models.SeanceTest;
import com.example.archi.repositories.SeanceTestRepository;

@Service
public class NotificationService {

    @Autowired
    private EmailService emailService;
    private SeanceTestRepository seanceTestRepository;
    public void sendConfirmationMessage(SeanceTest seance) {
        // Implémentez la logique pour envoyer un message de confirmation
        String message = "Votre séance de test a été confirmée.\n" +
                         "Client: " + seance.getClient().getFirstName() + " " + seance.getClient().getLastName() + "\n" +
                         "Voiture: " + seance.getVoiture().getMarque() + " " + seance.getVoiture().getModele() + "\n" +
                         "Date: " + seance.getDateTest();
        sendMessageToClient(seance.getClient().getEmail(), message);
    }

    public void sendCancellationMessage(SeanceTest seance) {
        // Implémentez la logique pour envoyer un message d'annulation
        String message = "Votre séance de test a été annulée.\n" +
                         "Client: " + seance.getClient().getFirstName() + " " + seance.getClient().getLastName() + "\n" +
                         "Voiture: " + seance.getVoiture().getMarque() + " " + seance.getVoiture().getModele() + "\n" +
                         "Date: " + seance.getDateTest();
                         sendMessageToClientCancel(seance.getClient().getEmail(), message);
    }

    // Méthode unique pour envoyer un message au client via EmailService
    private void sendMessageToClient(String clientEmail , String message) {
        emailService.sendEmail(clientEmail, "Confirmation de séance", message);  // Envoi d'email via le service EmailService
        System.out.println("Message envoyé à " + clientEmail + ": " + message);  // Optionnel, à des fins de debugging
    }
    private void sendMessageToClientCancel(String clientEmail , String message) {
        emailService.sendEmail(clientEmail, "annulation de séance", message);  // Envoi d'email via le service EmailService
        System.out.println("Message envoyé à " + clientEmail + ": " + message);  // Optionnel, à des fins de debugging
    }
    // Method to check if the test is completed and send the confirmation or cancellation email
   
   
}
