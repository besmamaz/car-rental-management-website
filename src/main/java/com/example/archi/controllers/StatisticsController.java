package com.example.archi.controllers;

import com.example.archi.dto.StatisticsDTO;
import com.example.archi.services.StatisticsService; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisticsController { 

    @Autowired
    private StatisticsService statisticsService; 

    @GetMapping("/statistics")
    public String getStatistics(Model model) {
        // Get the statistics DTO
        StatisticsDTO statistics = statisticsService.getStatistics(); 

        model.addAttribute("totalTests", statistics.getTotalTests());
        model.addAttribute("totalConfirmed", statistics.getTotalConfirmed());
        model.addAttribute("totalCompleted", statistics.getTotalCompleted());
        model.addAttribute("totalPending", statistics.getTotalPending());
        model.addAttribute("avgTestsPerMonth", statistics.getAvgTestsPerMonth());
        model.addAttribute("testsPerMonth", statistics.getTestsPerMonth()); 

        return "statistics";  
    }
}
