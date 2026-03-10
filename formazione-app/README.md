# 🎓 Gestione Formazione

Web Application per la gestione delle anagrafiche degli utenti impegnati in attività formative e posizioni lavorative.

## ✨ Caratteristiche

- **Autenticazione Sicura** con Spring Security
- **Gestione Ruoli**: ADMIN, FORMATORE, UTENTE
- **CRUD Completo** per utenti e attività formative
- **Dashboard Interattiva** con statistiche real-time
- **UI Moderna** con design dark theme professionale
- **Responsive Design** per desktop e mobile

## 🛠️ Tecnologie

| Componente | Tecnologia |
|------------|------------|
| Backend | Java 17+ (Spring Boot 3.2) |
| Frontend | HTML/CSS + Thymeleaf |
| Autenticazione | Spring Security 6 |
| Database | H2 (dev) / PostgreSQL (prod) |
| ORM | Hibernate (Spring Data JPA) |
| Build Tool | Maven |

## 🚀 Quick Start

### Prerequisiti
- Java 17 o superiore
- Maven 3.6+

### Installazione

```bash
# Clona o estrai il progetto
cd formazione-app

# Compila il progetto
mvn clean install

# Avvia l'applicazione
mvn spring-boot:run
```

L'applicazione sarà disponibile su: **http://localhost:8080**

### Credenziali Demo

| Ruolo | Username | Password |
|-------|----------|----------|
| Admin | admin | admin123 |
| Formatore | formatore | formatore123 |
| Utente | utente1 | utente123 |

## 📁 Struttura del Progetto

```
src/main/java/com/example/formazione/
├── FormazioneApplication.java    # Main class
├── config/                        # Security, inizializzazione dati
├── controller/                    # REST & MVC controllers
├── dto/                          # Data Transfer Objects
├── model/                        # Entità JPA (User, Role, Activity)
├── repository/                   # Spring Data JPA repositories
└── service/                      # Business logic

src/main/resources/
├── application.properties        # Configurazione
├── static/css/                   # Stili CSS
└── templates/                    # Template Thymeleaf
    ├── admin/                    # Pagine amministrazione
    ├── fragments/                # Componenti riutilizzabili
    └── user/                     # Pagine utente
```

## 🔐 Sicurezza e Ruoli

- `/admin/**` → Solo ADMIN
- `/formazione/**` → ADMIN + FORMATORE  
- `/profile/**` → Tutti gli utenti autenticati
- `/dashboard` → Tutti gli utenti autenticati

## 🗄️ Database

### Sviluppo (H2)
Database in-memory H2, si resetta ad ogni riavvio.
Console H2: http://localhost:8080/h2-console

### Produzione (PostgreSQL)
Modifica `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/formazione
spring.datasource.username=postgres
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

## 📊 Modello Dati

```
users (id, username, password, nome, cognome, email, ruolo_id, ...)
  │
  └── ruolo_id ──→ roles (id, nome, descrizione)
  │
  └── user_activities ──→ activities (id, nome, descrizione, data_inizio, ...)
```

## 🎨 UI Features

- **Dark Theme** con accenti blu/cyan
- **Animazioni fluide** per transizioni e hover
- **Cards moderne** per visualizzazione dati
- **Tabelle responsive** con filtri e ricerca
- **Form validati** con feedback visivo
- **Dashboard con statistiche** in tempo reale

## 📝 API Endpoints

### Autenticazione
- `GET /login` - Pagina login
- `POST /login` - Processo login
- `GET /logout` - Logout

### Dashboard
- `GET /dashboard` - Dashboard principale

### Gestione Utenti (Admin)
- `GET /admin/users` - Lista utenti
- `GET /admin/users/{id}` - Dettaglio utente
- `GET /admin/users/new` - Form nuovo utente
- `POST /admin/users/save` - Salva utente
- `POST /admin/users/{id}/delete` - Elimina utente

### Gestione Attività (Admin/Formatore)
- `GET /formazione/activities` - Lista attività
- `GET /formazione/activities/{id}` - Dettaglio attività
- `POST /formazione/activities/save` - Salva attività
- `POST /formazione/activities/{id}/delete` - Elimina attività

### Profilo Utente
- `GET /profile` - Visualizza profilo
- `GET /profile/edit` - Modifica profilo
- `GET /profile/activities` - Le mie attività

## 🔄 Sviluppi Futuri

- [ ] Notifiche email per assegnazioni
- [ ] Export PDF/Excel dei report
- [ ] Integrazione LDAP/Active Directory
- [ ] API REST per integrazioni esterne
- [ ] Calendario interattivo attività
- [ ] Sistema di notifiche in-app

## 📄 Licenza

MIT License - Libero per uso personale e commerciale.

---

Sviluppato con ❤️ usando Spring Boot e Thymeleaf
