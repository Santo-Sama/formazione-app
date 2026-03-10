package com.example.formazione.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false, length = 50)
    @NotBlank(message = "Username obbligatorio")
    @Size(min = 3, max = 50, message = "Username deve essere tra 3 e 50 caratteri")
    private String username;
    
    @Column(nullable = false)
    @NotBlank(message = "Password obbligatoria")
    private String password;
    
    @Column(nullable = false, length = 50)
    @NotBlank(message = "Nome obbligatorio")
    private String nome;
    
    @Column(nullable = false, length = 50)
    @NotBlank(message = "Cognome obbligatorio")
    private String cognome;
    
    @Column(unique = true, nullable = false, length = 100)
    @Email(message = "Email non valida")
    @NotBlank(message = "Email obbligatoria")
    private String email;
    
    @Column(length = 20)
    private String telefono;
    
    @Column(name = "codice_fiscale", length = 16)
    @Size(min = 16, max = 16, message = "Codice fiscale deve essere di 16 caratteri")
    private String codiceFiscale;
    
    @Column(name = "posizione_lavorativa", length = 100)
    private String posizioneLavorativa;
    
    @Column(length = 100)
    private String azienda;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ruolo_id")
    private Role ruolo;
    
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "user_activities",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "activity_id")
    )
    @Builder.Default
    private Set<Activity> activities = new HashSet<>();
    
    @Column(name = "data_registrazione")
    private LocalDateTime dataRegistrazione;
    
    @Column(name = "ultimo_accesso")
    private LocalDateTime ultimoAccesso;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean attivo = true;
    
    @Column(length = 500)
    private String note;
    
    @PrePersist
    protected void onCreate() {
        dataRegistrazione = LocalDateTime.now();
    }
    
    public String getNomeCompleto() {
        return nome + " " + cognome;
    }
    
    public int getNumeroAttivita() {
        return activities != null ? activities.size() : 0;
    }
    
    public boolean isAdmin() {
        return ruolo != null && "ADMIN".equals(ruolo.getNome());
    }
    
    public boolean isFormatore() {
        return ruolo != null && "FORMATORE".equals(ruolo.getNome());
    }
}
