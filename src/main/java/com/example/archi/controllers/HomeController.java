package com.example.archi.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String displayClientDashboard(Model model) {
        return "client-dashboard"; // Thymeleaf template name
    }
}
