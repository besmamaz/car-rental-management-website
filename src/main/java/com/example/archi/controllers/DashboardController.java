package com.example.archi.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.archi.models.SeanceTest;
import com.example.archi.models.Voiture;
import com.example.archi.services.CatalogueService;
import com.example.archi.services.SeanceTestService;

@Controller
public class DashboardController {
    
    @Autowired
    private CatalogueService catalogueService;

    @Autowired
    private SeanceTestService seanceTestService;  // Inject SeanceTestService

    // Agent Dashboard
    @GetMapping("/agent-dashboard")
    public String agentDashboard() {
        return "agent-dashboard"; // This is the HTML page for the agent dashboard
    }
    @GetMapping("/admin-dashboard")
    public String adminDashboard() {
        return "admin-dashboard";
    }
    // Marketing Dashboard
    @GetMapping("/marketing-dashboard")
    public String marketingDashboard() {
        return "marketing-dashboard"; // This is the HTML page for the marketing dashboard
    }

    // Test Agent Dashboard - Fetch SeanceTest data and display it
    @GetMapping("/test-dashboard")
    public String getSeances(Model model) {
        List<SeanceTest> pendingSeances = seanceTestService.getPendingSeances();
        List<SeanceTest> confirmedSeances = seanceTestService.getConfirmedSeances();
        List<SeanceTest> canceledSeances = seanceTestService.getCanceledSeances();

        model.addAttribute("seances", pendingSeances);
        model.addAttribute("confirmedSeances", confirmedSeances);
        model.addAttribute("canceledSeances", canceledSeances);

        return "test-dashboard";
    }

    // Client Dashboard - Display list of voitures
    @GetMapping("/client-dashboard")
    public String clientDashboard(Model model) {
        // Fetch voiture data from catalogueService
        List<Voiture> recommendedVoitures = catalogueService.getRecommendedVoitures();
        List<Voiture> allVoitures = catalogueService.getAllVoitures();

        // Add voiture data to the model
        model.addAttribute("recommendedVoitures", recommendedVoitures);
        model.addAttribute("allVoitures", allVoitures);

        // Return the "client-dashboard" view
        return "client-dashboard"; // Retourne la vue client-dashboard.html
    }
}