package com.example.formazione.repository;

import com.example.formazione.model.User;
import com.example.formazione.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByUsername(String username);
    
    Optional<User> findByEmail(String email);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
    
    List<User> findByRuolo(Role ruolo);
    
    List<User> findByAttivoTrue();
    
    @Query("SELECT u FROM User u WHERE u.ruolo.nome = :ruoloNome")
    List<User> findByRuoloNome(@Param("ruoloNome") String ruoloNome);
    
    @Query("SELECT u FROM User u WHERE " +
           "LOWER(u.nome) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.cognome) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(u.username) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<User> searchUsers(@Param("search") String search);
    
    @Query("SELECT COUNT(u) FROM User u WHERE u.ruolo.nome = :ruoloNome")
    long countByRuoloNome(@Param("ruoloNome") String ruoloNome);
    
    @Query("SELECT u FROM User u JOIN u.activities a WHERE a.id = :activityId")
    List<User> findByActivityId(@Param("activityId") Long activityId);
}
