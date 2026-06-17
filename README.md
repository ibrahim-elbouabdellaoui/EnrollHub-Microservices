# 🎓 EnrollHub — Système de Gestion des Inscriptions

> **Plateforme microservices** permettant aux étudiants de s'inscrire à des cours universitaires via une interface web moderne.

---

## 📋 Table des Matières

- [Vue d'ensemble](#-vue-densemble)
- [Architecture Globale](#-architecture-globale)
- [Services & Ports](#-services--ports)
- [Stack Technique](#-stack-technique)
- [Structure du Projet](#-structure-du-projet)
- [Modèle de Données](#-modèle-de-données)
- [Communication Inter-Services](#-communication-inter-services)
- [API Reference](#-api-reference)
- [Flux Métier](#-flux-métier)
- [Frontend](#-frontend)
- [Démarrage Rapide](#-démarrage-rapide)
- [Prérequis](#-prérequis)

---

## 🌐 Vue d'ensemble

**EnrollHub** est une application de gestion des inscriptions académiques construite sur une architecture **microservices Spring Boot**. Elle permet :

- 📝 L'inscription et la désinscription aux cours (avec fenêtre de 24h)
- 🔍 La recherche intelligente de cours via **Elasticsearch** (fuzzy search)
- 🌐 Un frontend React moderne consommant tous les services via un **API Gateway** unique

---

## 🏗️ Architecture Globale

```mermaid
graph TB
    subgraph "Client Layer"
        FE["🖥️ Frontend React + TypeScript<br/>Vite · TailwindCSS<br/>localhost:5173"]
    end

    subgraph "Infrastructure Layer"
        GW["🔀 API Gateway<br/>Spring Cloud Gateway<br/>:8080"]
        DS["🗺️ Discovery Server<br/>Netflix Eureka<br/>:8761"]
    end

    subgraph "Business Services"
        SS["👤 Student Service<br/>Spring Boot<br/>:8081"]
        CS["📚 Course Service<br/>Spring Boot<br/>:8082"]
        ES["📝 Enrollment Service<br/>Spring Boot<br/>:8083"]
    end

    subgraph "Data Layer"
        DB1[("🗄️ student_db<br/>MySQL")]
        DB2[("🗄️ course_db<br/>MySQL")]
        DB3[("🗄️ enrollment_db<br/>MySQL")]
        EL[("🔎 Elasticsearch<br/>:9200")]
    end

    FE -->|"HTTP / REST"| GW
    GW -->|"lb://student-service"| SS
    GW -->|"lb://course-service"| CS
    GW -->|"lb://enrollment-service"| ES

    SS <-->|"Eureka Register"| DS
    CS <-->|"Eureka Register"| DS
    ES <-->|"Eureka Register"| DS
    GW <-->|"Eureka Register"| DS

    ES -->|"OpenFeign"| SS
    ES -->|"OpenFeign"| CS
    CS -->|"OpenFeign"| ES

    SS --> DB1
    CS --> DB2
    CS --> EL
    ES --> DB3
```

---

## 🚀 Services & Ports

| Service            | Port   | Rôle                                              | Base de données     |
|--------------------|--------|---------------------------------------------------|---------------------|
| **Discovery Server** | `8761` | Registre Eureka — annuaire de services           | —                   |
| **API Gateway**    | `8080` | Point d'entrée unique, routage & CORS            | —                   |
| **Student Service** | `8081` | CRUD étudiants, recherche par CNIE               | `student_db` (MySQL) |
| **Course Service** | `8082` | CRUD cours, recherche fuzzy (Elasticsearch)      | `course_db` (MySQL) |
| **Enrollment Service** | `8083` | Inscriptions, dashboard, règle 24h             | `enrollment_db` (MySQL) |
| **Frontend**       | `5173` | Interface utilisateur React/Vite                 | —                   |
| **Elasticsearch**  | `9200` | Moteur de recherche full-text pour les cours     | —                   |

---

## 🛠️ Stack Technique

### Backend

| Technologie | Version | Usage |
|-------------|---------|-------|
| **Java** | 21 | Langage principal |
| **Spring Boot** | 3.4.6 (services) / 4.0.6 (discovery) | Framework applicatif |
| **Spring Cloud** | 2024.0.1 / 2025.1.1 | Écosystème microservices |
| **Spring Cloud Gateway** | 2024.0.1 | API Gateway réactif |
| **Netflix Eureka Server** | via Spring Cloud | Service Discovery |
| **Netflix Eureka Client** | via Spring Cloud | Enregistrement des services |
| **Spring Cloud OpenFeign** | via Spring Cloud | Client HTTP déclaratif inter-services |
| **Spring Data JPA** | via Spring Boot | ORM / Persistance |
| **Spring Data Elasticsearch** | via Spring Boot | Intégration Elasticsearch |
| **Hibernate** | via JPA | Implémentation ORM (DDL auto) |
| **MySQL Connector/J** | runtime | Driver JDBC MySQL |
| **Lombok** | 1.18.38 | Réduction du boilerplate Java |
| **Bean Validation (Jakarta)** | via Spring Boot | Validation des DTOs |
| **Maven** | via mvnw | Build tool & gestion des dépendances |

### Frontend

| Technologie | Version | Usage |
|-------------|---------|-------|
| **React** | 19.2.6 | Framework UI |
| **TypeScript** | ~6.0.2 | Typage statique |
| **Vite** | 8.0.12 | Build tool & dev server |
| **TailwindCSS** | 4.3.0 | Framework CSS utilitaire |
| **React Router DOM** | 7.17.0 | Routing SPA |
| **Axios** | 1.18.0 | Client HTTP vers l'API Gateway |
| **SweetAlert2** | 11.26.25 | Notifications et alertes UI |
| **Lucide React** | 1.18.0 | Bibliothèque d'icônes |
| **use-debounce** | 10.1.1 | Debounce pour la recherche |
| **ESLint** | 10.3.0 | Linting du code TypeScript |

### Infrastructure / Outils

| Outil | Usage |
|-------|-------|
| **Elasticsearch** | Moteur de recherche fuzzy pour les cours |
| **MySQL** | Base de données relationnelle (3 bases distinctes) |
| **Maven Wrapper** (`mvnw`) | Build reproductible sans installation Maven locale |
| **Git** | Contrôle de version |

---

## 📁 Structure du Projet

```
EnrollHub-Microservices/
│
├── 📂 discovery-server/          # Registre Eureka (Spring Boot 4.0.6)
│   ├── src/main/java/            # @EnableEurekaServer
│   └── src/main/resources/
│       └── application.properties  # port: 8761
│
├── 📂 api-gateway/               # Passerelle API unique (Spring Cloud Gateway)
│   ├── src/main/java/            # Application principale
│   └── src/main/resources/
│       └── application.properties  # Routes: /students/**, /courses/**, /enrollments/**
│
├── 📂 student-service/           # Microservice Étudiant
│   └── src/main/java/.../student_service/
│       ├── controllers/          # StudentController (REST)
│       ├── services/             # StudentService + StudentServiceImp
│       ├── repositories/         # StudentRepository (JPA)
│       ├── entities/             # Student (JPA Entity)
│       └── dtos/                 # StudentRequestDto, StudentResponseDto
│
├── 📂 course-service/            # Microservice Cours
│   └── src/main/java/.../course_service/
│       ├── controllers/          # CourseController (REST)
│       ├── services/             # CourseService + CourseServiceImpl
│       ├── repositories/         # CourseRepository (JPA) + CourseSearchRepository (ES)
│       ├── entities/             # Course (JPA) + CourseDocument (Elasticsearch)
│       ├── clients/              # EnrollmentClient (Feign)
│       └── dtos/                 # CourseRequestDto, CourseResponseDto
│
├── 📂 enrollment-service/        # Microservice Inscription
│   └── src/main/java/.../enrollment_service/
│       ├── controllers/          # EnrollmentController (REST)
│       ├── services/             # EnrollmentService + EnrollmentServiceImpl
│       ├── repositories/         # EnrollmentRepository (JPA)
│       ├── entities/             # Enrollment (JPA Entity)
│       ├── clients/              # StudentClient + CourseClient (Feign)
│       └── dtos/                 # EnrollmentRequestDto, EnrollmentResponseDto, StudentDto, CourseDto
│
└── 📂 frontend/                  # Interface React/TypeScript
    └── src/
        ├── components/
        │   ├── Login.tsx          # Connexion par CNIE
        │   ├── Navbar.tsx         # Barre de navigation
        │   ├── Dashboard.tsx      # Mes inscriptions (avec annulation)
        │   └── EnrollmentForm.tsx # Catalogue des cours + inscription
        ├── api.ts                 # Instance Axios (baseURL: http://localhost:8080)
        ├── App.tsx                # Router principal + gestion auth locale
        └── main.tsx               # Point d'entrée React
```

---

## 🗃️ Modèle de Données

### Student (student_db)

```mermaid
erDiagram
    STUDENT {
        Long id PK
        String cnie "Carte Nationale d'Identité Électronique"
        String firstName
        String lastName
        String email
    }
```

### Course (course_db)

```mermaid
erDiagram
    COURSE {
        Long id PK
        String title
        String description
        int credits
    }
    COURSE_DOCUMENT {
        Long id PK "Elasticsearch Document"
        String title
        String description
    }
```

### Enrollment (enrollment_db)

```mermaid
erDiagram
    ENROLLMENT {
        Long id PK
        Long studentId FK "Référence vers Student Service"
        Long courseId FK "Référence vers Course Service"
        LocalDateTime enrollmentDate
    }
```

> **Note :** Les bases de données sont indépendantes — pas de clés étrangères cross-service. La cohérence est assurée par les appels **OpenFeign** au moment de l'inscription.

---

## 🔗 Communication Inter-Services

```mermaid
sequenceDiagram
    participant FE as Frontend
    participant GW as API Gateway :8080
    participant ES as Enrollment Service :8083
    participant SS as Student Service :8081
    participant CS as Course Service :8082
    participant DB as enrollment_db

    FE->>GW: POST /enrollments { cnie, courseId }
    GW->>ES: forward (lb://enrollment-service)
    ES->>SS: GET /students/cnie/{cnie} [Feign]
    SS-->>ES: StudentDto { id, cnie, ... }
    ES->>CS: GET /courses/{courseId} [Feign]
    CS-->>ES: CourseDto { id, title, credits, ... }
    ES->>DB: countByCourseId(courseId) → vérifie < 3
    ES->>DB: save(Enrollment)
    DB-->>ES: Enrollment saved
    ES-->>GW: EnrollmentResponseDto
    GW-->>FE: 200 OK
```

### Clients Feign déclarés

| Service source | Client Feign | Appel |
|----------------|-------------|-------|
| **Enrollment Service** | `StudentClient` | `GET /students/cnie/{cnie}` → Student Service |
| **Enrollment Service** | `CourseClient` | `GET /courses/{id}` → Course Service |
| **Course Service** | `EnrollmentClient` | `GET /enrollments/count/{courseId}` → Enrollment Service |

---

## 📡 API Reference

### Student Service (`/students`)

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| `GET` | `/students` | Liste de tous les étudiants |
| `GET` | `/students/{id}` | Étudiant par ID |
| `GET` | `/students/cnie/{cnie}` | Étudiant par CNIE |
| `POST` | `/students` | Créer un étudiant |
| `PUT` | `/students/{id}` | Mettre à jour un étudiant |
| `DELETE` | `/students/{id}` | Supprimer un étudiant |

### Course Service (`/courses`)

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| `GET` | `/courses` | Liste de tous les cours (avec `enrolledCount`) |
| `GET` | `/courses/{id}` | Cours par ID |
| `GET` | `/courses/search?q={query}` | Recherche fuzzy via Elasticsearch |
| `POST` | `/courses` | Créer un cours |
| `PUT` | `/courses/{id}` | Mettre à jour un cours |
| `DELETE` | `/courses/{id}` | Supprimer un cours |

### Enrollment Service (`/enrollments`)

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| `POST` | `/enrollments` | Inscrire un étudiant à un cours |
| `GET` | `/enrollments/student/{cnie}` | Dashboard des inscriptions d'un étudiant |
| `DELETE` | `/enrollments/{id}` | Annuler une inscription (< 24h) |
| `GET` | `/enrollments/count/{courseId}` | Nombre d'inscrits pour un cours |

---

## ⚙️ Flux Métier

### Règles de Gestion

```mermaid
flowchart TD
    A[Étudiant demande inscription] --> B{Étudiant existe ?}
    B -- Non --> ERR1["❌ Erreur: Student not found"]
    B -- Oui --> C{Cours existe ?}
    C -- Non --> ERR2["❌ Erreur: Course not found"]
    C -- Oui --> D{Nombre inscrits >= 3 ?}
    D -- Oui --> ERR3["❌ Erreur: Course is full"]
    D -- Non --> E[Créer Enrollment avec date]
    E --> F["✅ Inscription réussie"]

    G[Étudiant demande annulation] --> H{Enrollment existe ?}
    H -- Non --> ERR4["❌ Erreur: Not found"]
    H -- Oui --> I{Délai < 24h ?}
    I -- Non --> ERR5["❌ Erreur: Délai expiré"]
    I -- Oui --> J["✅ Suppression OK"]
```

---

## 🎨 Frontend

### Pages & Navigation

```mermaid
stateDiagram-v2
    [*] --> Login: Première visite
    Login --> Dashboard: Connexion par CNIE (localStorage)
    Dashboard --> EnrollmentForm: Cliquer "Parcourir les cours"
    EnrollmentForm --> Dashboard: Inscription réussie
    Dashboard --> Login: Déconnexion
```

### Fonctionnalités UI

| Composant | Fonctionnalité |
|-----------|---------------|
| `Login.tsx` | Authentification simple par CNIE (stockée en localStorage) |
| `Navbar.tsx` | Navigation + affichage CNIE connecté + bouton déconnexion |
| `Dashboard.tsx` | Liste des inscriptions de l'étudiant, annulation si < 24h |
| `EnrollmentForm.tsx` | Catalogue de cours, filtre client-side, badge "Complet" si ≥ 3 inscrits |

### Gestion de l'état Auth

- L'identité est basée sur le **CNIE** de l'étudiant, stockée dans `localStorage`
- Pas de JWT ni session serveur — authentification légère orientée démonstration

---

## ⚡ Démarrage Rapide

### 1. Prérequis

- ☕ **Java 21+**
- 🐬 **MySQL** (port `3306`, user: `root`, password: `admin`)
- 🔎 **Elasticsearch** (port `9200`)
- 🟢 **Node.js 18+** + npm
- Maven (ou utiliser le wrapper `mvnw` inclus)

### 2. Démarrer les services Backend (dans l'ordre)

```bash
# 1. Discovery Server (Eureka)
cd discovery-server
./mvnw spring-boot:run

# 2. API Gateway
cd api-gateway
./mvnw spring-boot:run

# 3. Student Service
cd student-service
./mvnw spring-boot:run

# 4. Course Service
cd course-service
./mvnw spring-boot:run

# 5. Enrollment Service
cd enrollment-service
./mvnw spring-boot:run
```

### 3. Démarrer le Frontend

```bash
cd frontend
npm install
npm run dev
```

### 4. Accès

| Interface | URL |
|-----------|-----|
| **Application Web** | http://localhost:5173 |
| **Eureka Dashboard** | http://localhost:8761 |
| **API Gateway** | http://localhost:8080 |
| **Elasticsearch** | http://localhost:9200 |

---

## ⚙️ Configuration des Bases de Données

Les bases de données sont créées automatiquement au démarrage grâce à `createDatabaseIfNotExists=true` et `spring.jpa.hibernate.ddl-auto=update`.

| Service | Base | URL JDBC |
|---------|------|----------|
| student-service | `student_db` | `jdbc:mysql://localhost:3306/student_db` |
| course-service | `course_db` | `jdbc:mysql://localhost:3306/course_db` |
| enrollment-service | `enrollment_db` | `jdbc:mysql://localhost:3306/enrollment_db` |

> Identifiants par défaut : `root` / `admin` — à modifier pour la production.

---

## 👤 Auteur

**Ibrahim El Bouabdellaoui** — `com.ibrahim.enrollment`

---

*Projet académique — Architecture Microservices avec Spring Boot & React*
