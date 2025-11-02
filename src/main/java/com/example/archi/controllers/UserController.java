package com.example.archi.controllers;

import com.example.archi.models.User;
import com.example.archi.services.UserService;

import org.springframework.ui.Model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new User());
        return "signup"; // signup.html template
    }

    @PostMapping("/signup")
    public String registerUser(@ModelAttribute User user) {
        // Assign default role (e.g., CLIENT) or customize based on criteria
        user.setRole("ROLE_CLIENT");
        userService.saveUser(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // login.html template
    }
}
