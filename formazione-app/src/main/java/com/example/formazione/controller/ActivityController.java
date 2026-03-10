package com.example.formazione.controller;

import com.example.formazione.dto.ActivityDTO;
import com.example.formazione.model.Activity;
import com.example.formazione.model.User;
import com.example.formazione.service.ActivityService;
import com.example.formazione.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/formazione/activities")
@PreAuthorize("hasAnyRole('ADMIN', 'FORMATORE')")
@RequiredArgsConstructor
public class ActivityController {
    
    private final ActivityService activityService;
    private final UserService userService;
    
    @GetMapping
    public String listActivities(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String stato,
            Model model) {
        
        List<Activity> activities;
        if (search != null && !search.isEmpty()) {
            activities = activityService.searchActivities(search);
            model.addAttribute("search", search);
        } else if (stato != null && !stato.isEmpty()) {
            activities = activityService.findByStato(stato);
            model.addAttribute("selectedStato", stato);
        } else {
            activities = activityService.findAll();
        }
        
        model.addAttribute("activities", activities);
        return "admin/activities";
    }
    
    @GetMapping("/new")
    public String newActivityForm(Model model) {
        model.addAttribute("activityDTO", new ActivityDTO());
        model.addAttribute("isNew", true);
        return "admin/activity-form";
    }
    
    @GetMapping("/{id}")
    public String viewActivity(@PathVariable Long id, Model model) {
        Activity activity = activityService.findById(id)
            .orElseThrow(() -> new RuntimeException("Attività non trovata"));
        
        List<User> participants = userService.findByActivityId(id);
        List<User> availableUsers = userService.findAll();
        availableUsers.removeAll(participants);
        
        model.addAttribute("activity", activity);
        model.addAttribute("participants", participants);
        model.addAttribute("availableUsers", availableUsers);
        return "admin/activity-detail";
    }
    
    @GetMapping("/{id}/edit")
    public String editActivityForm(@PathVariable Long id, Model model) {
        Activity activity = activityService.findById(id)
            .orElseThrow(() -> new RuntimeException("Attività non trovata"));
        
        ActivityDTO dto = ActivityDTO.builder()
            .id(activity.getId())
            .nome(activity.getNome())
            .descrizione(activity.getDescrizione())
            .dataInizio(activity.getDataInizio())
            .dataFine(activity.getDataFine())
            .stato(activity.getStato())
            .luogo(activity.getLuogo())
            .maxPartecipanti(activity.getMaxPartecipanti())
            .build();
        
        model.addAttribute("activityDTO", dto);
        model.addAttribute("isNew", false);
        return "admin/activity-form";
    }
    
    @PostMapping("/save")
    public String saveActivity(
            @Valid @ModelAttribute ActivityDTO activityDTO,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            model.addAttribute("isNew", activityDTO.getId() == null);
            return "admin/activity-form";
        }
        
        Activity activity;
        if (activityDTO.getId() != null) {
            // Update
            activity = activityService.findById(activityDTO.getId())
                .orElseThrow(() -> new RuntimeException("Attività non trovata"));
        } else {
            // Create
            activity = new Activity();
        }
        
        activity.setNome(activityDTO.getNome());
        activity.setDescrizione(activityDTO.getDescrizione());
        activity.setDataInizio(activityDTO.getDataInizio());
        activity.setDataFine(activityDTO.getDataFine());
        activity.setStato(activityDTO.getStato());
        activity.setLuogo(activityDTO.getLuogo());
        activity.setMaxPartecipanti(activityDTO.getMaxPartecipanti());
        
        activityService.save(activity);
        
        String message = activityDTO.getId() != null ? 
            "Attività aggiornata con successo" : "Attività creata con successo";
        redirectAttributes.addFlashAttribute("successMessage", message);
        
        return "redirect:/formazione/activities";
    }
    
    @PostMapping("/{id}/delete")
    public String deleteActivity(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        activityService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Attività eliminata con successo");
        return "redirect:/formazione/activities";
    }
    
    @PostMapping("/{activityId}/participants/{userId}/add")
    public String addParticipant(
            @PathVariable Long activityId,
            @PathVariable Long userId,
            RedirectAttributes redirectAttributes) {
        activityService.addPartecipante(activityId, userId);
        redirectAttributes.addFlashAttribute("successMessage", "Partecipante aggiunto con successo");
        return "redirect:/formazione/activities/" + activityId;
    }
    
    @PostMapping("/{activityId}/participants/{userId}/remove")
    public String removeParticipant(
            @PathVariable Long activityId,
            @PathVariable Long userId,
            RedirectAttributes redirectAttributes) {
        activityService.removePartecipante(activityId, userId);
        redirectAttributes.addFlashAttribute("successMessage", "Partecipante rimosso con successo");
        return "redirect:/formazione/activities/" + activityId;
    }
}
