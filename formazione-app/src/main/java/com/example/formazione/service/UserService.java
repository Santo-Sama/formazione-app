package com.example.formazione.service;

import com.example.formazione.model.User;
import com.example.formazione.model.Role;
import com.example.formazione.model.Activity;
import com.example.formazione.repository.UserRepository;
import com.example.formazione.repository.RoleRepository;
import com.example.formazione.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final ActivityRepository activityRepository;
    private final PasswordEncoder passwordEncoder;
    
    public List<User> findAll() {
        return userRepository.findAll();
    }
    
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }
    
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public User save(User user) {
        if (user.getId() == null) {
            // Nuovo utente - cripta password
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setDataRegistrazione(LocalDateTime.now());
        }
        return userRepository.save(user);
    }
    
    public User update(User user) {
        return userRepository.save(user);
    }
    
    public void updatePassword(Long userId, String newPassword) {
        userRepository.findById(userId).ifPresent(user -> {
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
        });
    }
    
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
    
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
    
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    
    public List<User> findByRuolo(Role ruolo) {
        return userRepository.findByRuolo(ruolo);
    }
    
    public List<User> findByRuoloNome(String ruoloNome) {
        return userRepository.findByRuoloNome(ruoloNome);
    }
    
    public List<User> searchUsers(String search) {
        return userRepository.searchUsers(search);
    }
    
    public List<User> findActiveUsers() {
        return userRepository.findByAttivoTrue();
    }
    
    public void updateUltimoAccesso(String username) {
        userRepository.findByUsername(username).ifPresent(user -> {
            user.setUltimoAccesso(LocalDateTime.now());
            userRepository.save(user);
        });
    }
    
    public void assignActivity(Long userId, Long activityId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        Activity activity = activityRepository.findById(activityId)
            .orElseThrow(() -> new RuntimeException("Attività non trovata"));
        
        user.getActivities().add(activity);
        userRepository.save(user);
    }
    
    public void removeActivity(Long userId, Long activityId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        Activity activity = activityRepository.findById(activityId)
            .orElseThrow(() -> new RuntimeException("Attività non trovata"));
        
        user.getActivities().remove(activity);
        userRepository.save(user);
    }
    
    public long countTotal() {
        return userRepository.count();
    }
    
    public long countByRuolo(String ruoloNome) {
        return userRepository.countByRuoloNome(ruoloNome);
    }
    
    public List<User> findByActivityId(Long activityId) {
        return userRepository.findByActivityId(activityId);
    }
}
