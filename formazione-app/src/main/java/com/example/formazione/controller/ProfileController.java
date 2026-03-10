package com.example.formazione.controller;

import com.example.formazione.model.User;
import com.example.formazione.model.Activity;
import com.example.formazione.service.ActivityService;
import com.example.formazione.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {
    
    private final UserService userService;
    private final ActivityService activityService;
    
    @GetMapping
    public String viewProfile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername())
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        
        List<Activity> userActivities = activityService.findByUserId(user.getId());
        
        model.addAttribute("user", user);
        model.addAttribute("userActivities", userActivities);
        return "user/profile";
    }
    
    @GetMapping("/edit")
    public String editProfileForm(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername())
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        
        model.addAttribute("user", user);
        return "user/profile-edit";
    }
    
    @PostMapping("/update")
    public String updateProfile(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam String nome,
            @RequestParam String cognome,
            @RequestParam String email,
            @RequestParam(required = false) String telefono,
            RedirectAttributes redirectAttributes) {
        
        User user = userService.findByUsername(userDetails.getUsername())
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        
        user.setNome(nome);
        user.setCognome(cognome);
        user.setEmail(email);
        user.setTelefono(telefono);
        
        userService.update(user);
        
        redirectAttributes.addFlashAttribute("successMessage", "Profilo aggiornato con successo");
        return "redirect:/profile";
    }
    
    @GetMapping("/activities")
    public String myActivities(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername())
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        
        List<Activity> activities = activityService.findByUserId(user.getId());
        
        model.addAttribute("user", user);
        model.addAttribute("activities", activities);
        return "user/my-activities";
    }
}
