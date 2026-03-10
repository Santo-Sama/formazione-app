package com.example.formazione.repository;

import com.example.formazione.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {
    
    List<Activity> findByStato(String stato);
    
    List<Activity> findByDataInizioBetween(LocalDate start, LocalDate end);
    
    List<Activity> findByDataInizioAfter(LocalDate date);
    
    @Query("SELECT a FROM Activity a WHERE " +
           "LOWER(a.nome) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(a.descrizione) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<Activity> searchActivities(@Param("search") String search);
    
    @Query("SELECT a FROM Activity a WHERE a.stato = 'ATTIVA' ORDER BY a.dataInizio ASC")
    List<Activity> findActiveActivities();
    
    @Query("SELECT a FROM Activity a WHERE a.dataFine < :date AND a.stato != 'COMPLETATA'")
    List<Activity> findExpiredActivities(@Param("date") LocalDate date);
    
    @Query("SELECT COUNT(a) FROM Activity a WHERE a.stato = :stato")
    long countByStato(@Param("stato") String stato);
    
    @Query("SELECT a FROM Activity a JOIN a.partecipanti u WHERE u.id = :userId")
    List<Activity> findByUserId(@Param("userId") Long userId);
}
