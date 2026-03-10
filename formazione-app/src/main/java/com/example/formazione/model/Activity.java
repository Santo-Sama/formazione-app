package com.example.formazione.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "activities")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Activity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String nome;
    
    @Column(length = 1000)
    private String descrizione;
    
    @Column(name = "data_inizio")
    private LocalDate dataInizio;
    
    @Column(name = "data_fine")
    private LocalDate dataFine;
    
    @Column(length = 50)
    private String stato; // ATTIVA, COMPLETATA, PIANIFICATA
    
    @Column(length = 100)
    private String luogo;
    
    @Column(name = "max_partecipanti")
    private Integer maxPartecipanti;
    
    @ManyToMany(mappedBy = "activities")
    @Builder.Default
    private Set<User> partecipanti = new HashSet<>();
    
    public int getNumeroPartecipanti() {
        return partecipanti != null ? partecipanti.size() : 0;
    }
    
    public boolean isAttiva() {
        return "ATTIVA".equals(stato);
    }
    
    public boolean isPianificata() {
        return "PIANIFICATA".equals(stato);
    }
    
    public boolean isCompletata() {
        return "COMPLETATA".equals(stato);
    }
}
