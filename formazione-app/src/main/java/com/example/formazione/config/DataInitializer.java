package com.example.formazione.config;

import com.example.formazione.model.Activity;
import com.example.formazione.model.Role;
import com.example.formazione.model.User;
import com.example.formazione.repository.ActivityRepository;
import com.example.formazione.repository.RoleRepository;
import com.example.formazione.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) {
        if (roleRepository.count() == 0) {
            log.info("Inizializzazione dati di default...");
            
            // Crea ruoli
            Role adminRole = roleRepository.save(new Role("ADMIN", "Amministratore del sistema"));
            Role formatoreRole = roleRepository.save(new Role("FORMATORE", "Formatore aziendale"));
            Role utenteRole = roleRepository.save(new Role("UTENTE", "Utente standard"));
            
            log.info("Ruoli creati: ADMIN, FORMATORE, UTENTE");
            
            // Crea utenti di esempio
            User admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .nome("Mario")
                .cognome("Rossi")
                .email("admin@example.com")
                .telefono("+39 02 1234567")
                .ruolo(adminRole)
                .posizioneLavorativa("System Administrator")
                .azienda("Example Corp")
                .attivo(true)
                .dataRegistrazione(LocalDateTime.now())
                .build();
            userRepository.save(admin);
            
            User formatore = User.builder()
                .username("formatore")
                .password(passwordEncoder.encode("formatore123"))
                .nome("Giulia")
                .cognome("Bianchi")
                .email("formatore@example.com")
                .telefono("+39 02 7654321")
                .ruolo(formatoreRole)
                .posizioneLavorativa("Senior Trainer")
                .azienda("Example Corp")
                .attivo(true)
                .dataRegistrazione(LocalDateTime.now())
                .build();
            userRepository.save(formatore);
            
            User utente1 = User.builder()
                .username("utente1")
                .password(passwordEncoder.encode("utente123"))
                .nome("Luca")
                .cognome("Verdi")
                .email("luca.verdi@example.com")
                .telefono("+39 333 1234567")
                .codiceFiscale("VRDLCU85M15H501X")
                .ruolo(utenteRole)
                .posizioneLavorativa("Software Developer")
                .azienda("Tech Solutions")
                .attivo(true)
                .dataRegistrazione(LocalDateTime.now())
                .build();
            userRepository.save(utente1);
            
            User utente2 = User.builder()
                .username("utente2")
                .password(passwordEncoder.encode("utente123"))
                .nome("Sara")
                .cognome("Neri")
                .email("sara.neri@example.com")
                .telefono("+39 333 7654321")
                .codiceFiscale("NRISRA90D50H501Z")
                .ruolo(utenteRole)
                .posizioneLavorativa("Project Manager")
                .azienda("Business Corp")
                .attivo(true)
                .dataRegistrazione(LocalDateTime.now())
                .build();
            userRepository.save(utente2);
            
            User utente3 = User.builder()
                .username("utente3")
                .password(passwordEncoder.encode("utente123"))
                .nome("Marco")
                .cognome("Gialli")
                .email("marco.gialli@example.com")
                .ruolo(utenteRole)
                .posizioneLavorativa("Data Analyst")
                .azienda("Analytics Ltd")
                .attivo(true)
                .dataRegistrazione(LocalDateTime.now())
                .build();
            userRepository.save(utente3);
            
            log.info("Utenti creati: admin, formatore, utente1, utente2, utente3");
            
            // Crea attività formative di esempio
            Activity corso1 = Activity.builder()
                .nome("Corso Java Avanzato")
                .descrizione("Corso avanzato di programmazione Java con focus su Spring Boot e microservizi.")
                .dataInizio(LocalDate.now().plusDays(7))
                .dataFine(LocalDate.now().plusDays(14))
                .stato("PIANIFICATA")
                .luogo("Aula A - Milano")
                .maxPartecipanti(20)
                .build();
            activityRepository.save(corso1);
            
            Activity corso2 = Activity.builder()
                .nome("Workshop Agile & Scrum")
                .descrizione("Workshop pratico sulle metodologie Agile e framework Scrum.")
                .dataInizio(LocalDate.now().minusDays(2))
                .dataFine(LocalDate.now().plusDays(3))
                .stato("ATTIVA")
                .luogo("Sala Conferenze - Roma")
                .maxPartecipanti(15)
                .build();
            activityRepository.save(corso2);
            
            Activity corso3 = Activity.builder()
                .nome("Sicurezza Informatica Base")
                .descrizione("Corso base sulla sicurezza informatica e best practices aziendali.")
                .dataInizio(LocalDate.now().minusDays(30))
                .dataFine(LocalDate.now().minusDays(23))
                .stato("COMPLETATA")
                .luogo("Online - Teams")
                .maxPartecipanti(50)
                .build();
            activityRepository.save(corso3);
            
            Activity corso4 = Activity.builder()
                .nome("Leadership & Management")
                .descrizione("Corso di formazione per manager e team leader.")
                .dataInizio(LocalDate.now().plusDays(30))
                .dataFine(LocalDate.now().plusDays(32))
                .stato("PIANIFICATA")
                .luogo("Hotel Excelsior - Napoli")
                .maxPartecipanti(25)
                .build();
            activityRepository.save(corso4);
            
            Activity corso5 = Activity.builder()
                .nome("Data Science con Python")
                .descrizione("Introduzione alla Data Science usando Python, Pandas e Scikit-learn.")
                .dataInizio(LocalDate.now())
                .dataFine(LocalDate.now().plusDays(10))
                .stato("ATTIVA")
                .luogo("Aula B - Milano")
                .maxPartecipanti(18)
                .build();
            activityRepository.save(corso5);
            
            log.info("Attività formative create");
            
            // Assegna partecipanti
            utente1.getActivities().addAll(Arrays.asList(corso2, corso5));
            userRepository.save(utente1);
            
            utente2.getActivities().addAll(Arrays.asList(corso2, corso4));
            userRepository.save(utente2);
            
            utente3.getActivities().add(corso5);
            userRepository.save(utente3);
            
            log.info("Assegnazioni utente-attività completate");
            log.info("===========================================");
            log.info("CREDENZIALI DI ACCESSO:");
            log.info("Admin: admin / admin123");
            log.info("Formatore: formatore / formatore123");
            log.info("Utente: utente1 / utente123");
            log.info("===========================================");
        }
    }
}
