package com.example.formazione.controller;

import com.example.formazione.dto.UserDTO;
import com.example.formazione.model.User;
import com.example.formazione.model.Activity;
import com.example.formazione.service.ActivityService;
import com.example.formazione.service.RoleService;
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
@RequestMapping("/admin/users")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class UserController {
    
    private final UserService userService;
    private final RoleService roleService;
    private final ActivityService activityService;
    
    @GetMapping
    public String listUsers(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String ruolo,
            Model model) {
        
        List<User> users;
        if (search != null && !search.isEmpty()) {
            users = userService.searchUsers(search);
            model.addAttribute("search", search);
        } else if (ruolo != null && !ruolo.isEmpty()) {
            users = userService.findByRuoloNome(ruolo);
            model.addAttribute("selectedRuolo", ruolo);
        } else {
            users = userService.findAll();
        }
        
        model.addAttribute("users", users);
        model.addAttribute("roles", roleService.findAll());
        return "admin/users";
    }
    
    @GetMapping("/new")
    public String newUserForm(Model model) {
        model.addAttribute("userDTO", new UserDTO());
        model.addAttribute("roles", roleService.findAll());
        model.addAttribute("isNew", true);
        return "admin/user-form";
    }
    
    @GetMapping("/{id}")
    public String viewUser(@PathVariable Long id, Model model) {
        User user = userService.findById(id)
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        
        List<Activity> userActivities = activityService.findByUserId(id);
        List<Activity> availableActivities = activityService.findAll();
        availableActivities.removeAll(userActivities);
        
        model.addAttribute("user", user);
        model.addAttribute("userActivities", userActivities);
        model.addAttribute("availableActivities", availableActivities);
        return "admin/user-detail";
    }
    
    @GetMapping("/{id}/edit")
    public String editUserForm(@PathVariable Long id, Model model) {
        User user = userService.findById(id)
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        
        UserDTO dto = UserDTO.builder()
            .id(user.getId())
            .username(user.getUsername())
            .nome(user.getNome())
            .cognome(user.getCognome())
            .email(user.getEmail())
            .telefono(user.getTelefono())
            .codiceFiscale(user.getCodiceFiscale())
            .posizioneLavorativa(user.getPosizioneLavorativa())
            .azienda(user.getAzienda())
            .ruoloId(user.getRuolo() != null ? user.getRuolo().getId() : null)
            .attivo(user.getAttivo())
            .note(user.getNote())
            .build();
        
        model.addAttribute("userDTO", dto);
        model.addAttribute("roles", roleService.findAll());
        model.addAttribute("isNew", false);
        return "admin/user-form";
    }
    
    @PostMapping("/save")
    public String saveUser(
            @Valid @ModelAttribute UserDTO userDTO,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {
        
        if (result.hasErrors()) {
            model.addAttribute("roles", roleService.findAll());
            model.addAttribute("isNew", userDTO.getId() == null);
            return "admin/user-form";
        }
        
        // Verifica duplicati
        if (userDTO.getId() == null) {
            if (userService.existsByUsername(userDTO.getUsername())) {
                result.rejectValue("username", "error.userDTO", "Username già in uso");
                model.addAttribute("roles", roleService.findAll());
                model.addAttribute("isNew", true);
                return "admin/user-form";
            }
            if (userService.existsByEmail(userDTO.getEmail())) {
                result.rejectValue("email", "error.userDTO", "Email già in uso");
                model.addAttribute("roles", roleService.findAll());
                model.addAttribute("isNew", true);
                return "admin/user-form";
            }
        }
        
        User user;
        if (userDTO.getId() != null) {
            // Update
            user = userService.findById(userDTO.getId())
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));
            user.setNome(userDTO.getNome());
            user.setCognome(userDTO.getCognome());
            user.setEmail(userDTO.getEmail());
            user.setTelefono(userDTO.getTelefono());
            user.setCodiceFiscale(userDTO.getCodiceFiscale());
            user.setPosizioneLavorativa(userDTO.getPosizioneLavorativa());
            user.setAzienda(userDTO.getAzienda());
            user.setAttivo(userDTO.getAttivo());
            user.setNote(userDTO.getNote());
            
            if (userDTO.getRuoloId() != null) {
                roleService.findById(userDTO.getRuoloId()).ifPresent(user::setRuolo);
            }
            
            userService.update(user);
            redirectAttributes.addFlashAttribute("successMessage", "Utente aggiornato con successo");
        } else {
            // Create
            user = User.builder()
                .username(userDTO.getUsername())
                .password(userDTO.getPassword())
                .nome(userDTO.getNome())
                .cognome(userDTO.getCognome())
                .email(userDTO.getEmail())
                .telefono(userDTO.getTelefono())
                .codiceFiscale(userDTO.getCodiceFiscale())
                .posizioneLavorativa(userDTO.getPosizioneLavorativa())
                .azienda(userDTO.getAzienda())
                .attivo(userDTO.getAttivo() != null ? userDTO.getAttivo() : true)
                .note(userDTO.getNote())
                .build();
            
            if (userDTO.getRuoloId() != null) {
                roleService.findById(userDTO.getRuoloId()).ifPresent(user::setRuolo);
            }
            
            userService.save(user);
            redirectAttributes.addFlashAttribute("successMessage", "Utente creato con successo");
        }
        
        return "redirect:/admin/users";
    }
    
    @PostMapping("/{id}/delete")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        userService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Utente eliminato con successo");
        return "redirect:/admin/users";
    }
    
    @PostMapping("/{userId}/activities/{activityId}/assign")
    public String assignActivity(
            @PathVariable Long userId,
            @PathVariable Long activityId,
            RedirectAttributes redirectAttributes) {
        userService.assignActivity(userId, activityId);
        redirectAttributes.addFlashAttribute("successMessage", "Attività assegnata con successo");
        return "redirect:/admin/users/" + userId;
    }
    
    @PostMapping("/{userId}/activities/{activityId}/remove")
    public String removeActivity(
            @PathVariable Long userId,
            @PathVariable Long activityId,
            RedirectAttributes redirectAttributes) {
        userService.removeActivity(userId, activityId);
        redirectAttributes.addFlashAttribute("successMessage", "Attività rimossa con successo");
        return "redirect:/admin/users/" + userId;
    }
    
    @PostMapping("/{id}/toggle-status")
    public String toggleUserStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        User user = userService.findById(id)
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        user.setAttivo(!user.getAttivo());
        userService.update(user);
        
        String status = user.getAttivo() ? "attivato" : "disattivato";
        redirectAttributes.addFlashAttribute("successMessage", "Utente " + status + " con successo");
        return "redirect:/admin/users";
    }
}
