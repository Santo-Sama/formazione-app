package com.example.formazione.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false, length = 50)
    private String nome;
    
    @Column(length = 255)
    private String descrizione;
    
    @OneToMany(mappedBy = "ruolo")
    @Builder.Default
    private Set<User> users = new HashSet<>();
    
    public Role(String nome, String descrizione) {
        this.nome = nome;
        this.descrizione = descrizione;
    }
}
