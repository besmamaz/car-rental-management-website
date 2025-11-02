package com.example.archi.controllers;

import com.example.archi.models.Commande;

import com.example.archi.services.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CommandeController {

    
        @Autowired
        private CommandeService commandeService;
    
        @GetMapping("/commandes")
        public String afficherCommandes(Model model) {
            try {
                List<Commande> commandes = commandeService.getAllCommandes();
                model.addAttribute("commandes", commandes);
                return "commandes";
            } catch (Exception e) {
                e.printStackTrace(); // Add this to see the full error
                model.addAttribute("error", e.getMessage());
                return "error";
            }
        }
    
    
    // Changer le statut d'une commande à "confirmée"
    @PostMapping("/confirmerCommande")
    public String confirmerCommande(@RequestParam Long idCommande) {
        commandeService.changerStatutCommande(idCommande, "CONFIRMEE");
        return "redirect:/commandes"; // Redirige vers la page des commandes
    }

    // Changer le statut d'une commande à "annulée"
    @PostMapping("/annulerCommande")
    public String annulerCommande(@RequestParam Long idCommande) {
        commandeService.changerStatutCommande(idCommande, "ANNULEE");
        return "redirect:/commandes"; // Redirige vers la page des commandes
    }
}
