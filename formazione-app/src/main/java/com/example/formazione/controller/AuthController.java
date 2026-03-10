package com.example.formazione.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    
    @GetMapping("/login")
    public String login(
            @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            @RequestParam(value = "expired", required = false) String expired,
            Model model) {
        
        if (error != null) {
            model.addAttribute("errorMessage", "Credenziali non valide. Riprova.");
        }
        
        if (logout != null) {
            model.addAttribute("successMessage", "Logout effettuato con successo.");
        }
        
        if (expired != null) {
            model.addAttribute("errorMessage", "Sessione scaduta. Effettua nuovamente il login.");
        }
        
        return "login";
    }
    
    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied";
    }
}
