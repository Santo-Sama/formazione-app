package com.example.formazione.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    
    private Long id;
    
    @NotBlank(message = "Username obbligatorio")
    @Size(min = 3, max = 50)
    private String username;
    
    @Size(min = 6, message = "Password deve essere almeno 6 caratteri")
    private String password;
    
    @NotBlank(message = "Nome obbligatorio")
    private String nome;
    
    @NotBlank(message = "Cognome obbligatorio")
    private String cognome;
    
    @Email(message = "Email non valida")
    @NotBlank(message = "Email obbligatoria")
    private String email;
    
    private String telefono;
    
    @Size(min = 16, max = 16, message = "Codice fiscale deve essere 16 caratteri")
    private String codiceFiscale;
    
    private String posizioneLavorativa;
    
    private String azienda;
    
    private Long ruoloId;
    
    private Boolean attivo;
    
    private String note;
}
