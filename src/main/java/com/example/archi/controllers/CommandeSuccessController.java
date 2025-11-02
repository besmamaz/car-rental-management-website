
package com.example.archi.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.archi.models.Commande;
import com.example.archi.repositories.CommandeRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class CommandeSuccessController {

     @Autowired
    private CommandeRepository commandeRepository;

  

    @GetMapping("/commande-success")
    public String afficherFacture(Model model, HttpSession session) {
        // Récupérer l'ID de la commande depuis la session
        Long commandeId = (Long) session.getAttribute("commandeId");

        if (commandeId == null) {
            return "error"; // Si l'ID de la commande n'est pas trouvé dans la session
        }

        // Récupérer la commande par son ID
        Commande commande = commandeRepository.findById(commandeId)
            .orElseThrow(() -> new RuntimeException("Commande introuvable"));

        // Ajouter la commande au modèle pour l'afficher dans la page Thymeleaf
        model.addAttribute("commande", commande);

        // Supprimer l'ID de la session après l'avoir utilisé
        session.removeAttribute("commandeId");

        return "commande-success"; // Page de facture
    }
}
