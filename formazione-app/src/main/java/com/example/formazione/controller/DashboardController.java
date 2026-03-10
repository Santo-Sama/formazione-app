package com.example.formazione.controller;

import com.example.formazione.model.User;
import com.example.formazione.service.ActivityService;
import com.example.formazione.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DashboardController {
    
    private final UserService userService;
    private final ActivityService activityService;
    
    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }
    
    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User currentUser = userService.findByUsername(userDetails.getUsername())
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        
        // Aggiorna ultimo accesso
        userService.updateUltimoAccesso(userDetails.getUsername());
        
        model.addAttribute("currentUser", currentUser);
        model.addAttribute("totalUsers", userService.countTotal());
        model.addAttribute("totalActivities", activityService.countTotal());
        model.addAttribute("activeActivities", activityService.countByStato("ATTIVA"));
        model.addAttribute("plannedActivities", activityService.countByStato("PIANIFICATA"));
        model.addAttribute("completedActivities", activityService.countByStato("COMPLETATA"));
        model.addAttribute("recentActivities", activityService.findActiveActivities());
        model.addAttribute("upcomingActivities", activityService.findUpcoming());
        
        // Statistiche per ruolo
        model.addAttribute("adminCount", userService.countByRuolo("ADMIN"));
        model.addAttribute("formatoreCount", userService.countByRuolo("FORMATORE"));
        model.addAttribute("utenteCount", userService.countByRuolo("UTENTE"));
        
        return "dashboard";
    }
}
