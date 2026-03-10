package com.example.formazione.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityDTO {
    
    private Long id;
    
    @NotBlank(message = "Nome attività obbligatorio")
    @Size(max = 100)
    private String nome;
    
    @Size(max = 1000)
    private String descrizione;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataInizio;
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dataFine;
    
    private String stato;
    
    private String luogo;
    
    @Min(value = 1, message = "Minimo 1 partecipante")
    private Integer maxPartecipanti;
}
