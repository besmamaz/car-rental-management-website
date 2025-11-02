package com.example.archi.controllers;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.archi.models.Commande;
import com.example.archi.models.User;
import com.example.archi.models.Voiture;
import com.example.archi.services.FormCommandeService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/effectuer-commande")
public class FormCommandeController {

    @Autowired
    private FormCommandeService formCommandeService;


  
    @GetMapping("/{voitureId}")
    public String showForm(@PathVariable Long voitureId, Model model) {
        // Vérifie si l'utilisateur est authentifié
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal() instanceof String) {
            return "redirect:/login";
        }

        // Récupère l'utilisateur connecté
        User user = (User) authentication.getPrincipal();
        System.out.println("User ID: " + user.getId());

        // Récupère la voiture demandée
        Voiture voiture = formCommandeService.findVoitureById(voitureId);
        if (voiture == null) {
            return "error"; // Page d'erreur si la voiture n'existe pas
        }

        // Prépare les données pour le formulaire
        Commande commande = new Commande();
        commande.setUser(user);
        commande.setVoiture(voiture);
        commande.setAcompte(voiture.getPrix() * 0.1); 
        commande.setPrixTotal(voiture.getPrix()); // Remplacez getPrix() par la méthode correcte
        commande.setDateCommande(LocalDateTime.now());
        System.out.println("Prix total: " + commande.getPrixTotal());

        model.addAttribute("commande", commande);

        return "effectuer-commande"; // Affiche la page Thymeleaf
    }

    @PostMapping
    public String submitCommande(@Valid @ModelAttribute Commande commande, BindingResult result, Model model, HttpSession session) {
        if (result.hasErrors()) {
            return "effectuer-commande";
        }

        // Sauvegarder la commande avec les détails
        formCommandeService.saveCommande(commande, commande.getDetailsCommande(), commande.getPaiement());

        // Stocker l'ID de la commande dans la session
        session.setAttribute("commandeId", commande.getIdCommande());

        // Redirection vers la page facture sans passer l'ID dans l'URL
        return "redirect:/commande-success";
    }
   
}
