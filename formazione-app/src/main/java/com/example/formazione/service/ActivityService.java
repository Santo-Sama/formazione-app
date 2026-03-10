package com.example.formazione.service;

import com.example.formazione.model.Activity;
import com.example.formazione.model.User;
import com.example.formazione.repository.ActivityRepository;
import com.example.formazione.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ActivityService {
    
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;
    
    public List<Activity> findAll() {
        return activityRepository.findAll();
    }
    
    public Optional<Activity> findById(Long id) {
        return activityRepository.findById(id);
    }
    
    public Activity save(Activity activity) {
        return activityRepository.save(activity);
    }
    
    public void delete(Long id) {
        activityRepository.deleteById(id);
    }
    
    public List<Activity> findByStato(String stato) {
        return activityRepository.findByStato(stato);
    }
    
    public List<Activity> findActiveActivities() {
        return activityRepository.findActiveActivities();
    }
    
    public List<Activity> searchActivities(String search) {
        return activityRepository.searchActivities(search);
    }
    
    public List<Activity> findUpcoming() {
        return activityRepository.findByDataInizioAfter(LocalDate.now());
    }
    
    public List<Activity> findByDateRange(LocalDate start, LocalDate end) {
        return activityRepository.findByDataInizioBetween(start, end);
    }
    
    public void addPartecipante(Long activityId, Long userId) {
        Activity activity = activityRepository.findById(activityId)
            .orElseThrow(() -> new RuntimeException("Attività non trovata"));
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        
        activity.getPartecipanti().add(user);
        activityRepository.save(activity);
    }
    
    public void removePartecipante(Long activityId, Long userId) {
        Activity activity = activityRepository.findById(activityId)
            .orElseThrow(() -> new RuntimeException("Attività non trovata"));
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Utente non trovato"));
        
        activity.getPartecipanti().remove(user);
        activityRepository.save(activity);
    }
    
    public long countTotal() {
        return activityRepository.count();
    }
    
    public long countByStato(String stato) {
        return activityRepository.countByStato(stato);
    }
    
    public List<Activity> findByUserId(Long userId) {
        return activityRepository.findByUserId(userId);
    }
    
    public void updateExpiredActivities() {
        List<Activity> expired = activityRepository.findExpiredActivities(LocalDate.now());
        expired.forEach(activity -> {
            activity.setStato("COMPLETATA");
            activityRepository.save(activity);
        });
    }
}
