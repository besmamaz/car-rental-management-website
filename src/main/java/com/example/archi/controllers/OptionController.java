package com.example.archi.controllers;

import com.example.archi.models.Catalogue;
import com.example.archi.models.Option;
import com.example.archi.models.Voiture;
import com.example.archi.services.OptionService;
import com.example.archi.services.VoitureService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OptionController {
    private final OptionService optionService;
    private final VoitureService voitureService;

    public OptionController(OptionService optionService, VoitureService voitureService) {
        this.optionService = optionService;
        this.voitureService = voitureService;
    }

    @PostMapping("/option/create")
    public String createOption(@RequestParam String name) {

        Option option = new Option();
        option.setName(name);

        optionService.addOption(option);

        return "redirect:/admin-dashboard";
    }
}

