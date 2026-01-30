# TP5 - Streaming MVC Platform

A robust, multi-interface video streaming platform implementation in Java. It features both a **Console Interface** (for concept mastery) and a **Modern Web Interface** (Spring Boot + React), demonstrating Advanced Object-Oriented Programming concepts, **MVC Architecture**, **Factory Design Pattern**, and **REST API** integration.

## 📋 Project Overview

This application simulates a subscription-based streaming service where users can sign up, choose a subscription plan (Free, Basic, Premium), and access a catalog of videos based on their tier. The project strictly enforces separation of concerns through a layered architecture, ensuring maintainability and scalability.

### Key Features

*   **Subscription Management**: Three tiers of service with varying access levels.
    *   **FREE**: Access to limited content (SD quality).
    *   **BASIC**: Access to Free + Basic content (HD quality).
    *   **PREMIUM**: Unlimited access to the entire catalog (4K quality).
*   **Factory Pattern**: Centralized object creation for subscription plans via `SubscriptionFactory`.
*   **MVC Architecture**:
    *   **Model**: Business entities (User, Video, Plans) and Logic (Services).
    *   **View**:
        *   *Console*: `StreamingUI` (Java CLI).
        *   *Web*: React Frontend (Vite + Tailwind CSS).
    *   **Controller**:
        *   *Console*: `UserManagementController`, `StreamingController`.
        *   *Web*: REST Controllers (Spring Boot).
*   **Data Persistence**: In-memory repositories simulates a database for Users and Videos.
*   **Exception Handling**: Custom exceptions for business rules (e.g., `UserAlreadyExistsException`, `UserNotFoundException`).
*   **Modern UI (Web)**: Glassmorphism design with interactive animations.

## 🏗 Architecture

The project follows a strict layered architecture, adapted for both environments:

| Layer | Component | Responsibility |
|-------|-----------|----------------|
| **View (Web)** | `React App` | Modern UI with Tailwind CSS & Glassmorphism. |
| **View (Console)** | `StreamingUI` | Handles user input and displays output. Zero business logic. |
| **Controller (Web)** | `RestControllers` | Exposes Business Logic via JSON APIs. |
| **Controller (Console)** | `StreamingController` | Orchestrates streaming sessions in CLI. |
| **Service** | `VideoService` | Business logic for video filtering and access control. |
| **Repository** | `VideoRepository` | Data access for video catalog. |
| **Model** | `User`, `Video` | Core domain entities. |

### Dependency Injection
Dependencies are injected via constructors (Constructor Injection), ensuring loose coupling and easier testing. The `Main` class acts as the bootstrapper to wire everything together.

## 🚀 Getting Started

### Prerequisites

*   **Java 17** or higher
*   **Maven** 3.6+
*   **Node.js 18+** & **npm** (For Web Interface)

### Installation

1.  Clone the repository:
    ```bash
    git clone <repository-url>
    cd TP5
    ```

2.  Compile the project:
    ```bash
    mvn clean compile
    ```

### Running the Application

#### Option 1: Console Application (Legacy)

run the classic console application:
```bash
mvn exec:java
```

#### Option 2: Web Application (Modern)

**1. Start the Backend (Spring Boot)**
This exposes the REST API at `http://localhost:8080/api`.
```bash
mvn spring-boot:run
```

**2. Start the Frontend (React)**
Open a new terminal:
```bash
cd frontend
npm install  # First time only
npm run dev
```
The application will launch at `http://localhost:5173`.

### Running Tests

The project includes a suite of JUnit 5 tests covering factory logic, user management, and video access rules.

```bash
mvn test
```

## 🎮 Usage Guide

Upon launching the application, you will be interacting with the console menu:

1.  **Welcome Screen**: You will be prompted to create an initial user.
2.  **Main Menu**:
    *   **1. Afficher toutes les vidéos**: Lists the entire catalog, showing which plan is required for each video.
    *   **2. Afficher les vidéos accessibles**: Lists only the videos your current subscription allows you to watch.
    *   **3. Afficher mon abonnement**: Shows your current plan details (Type, Price, Description).
    *   **4. Changer de plan**:Upgrade or downgrade your subscription tier.
    *   **5. Quitter**: Exits the application.

### Example Scenario

1.  Start as a **FREE** user.
2.  Select "Afficher les vidéos accessibles" -> You will see only Free videos (e.g., "Breaking Bad", "Narcos").
3.  Select "Changer de plan" and choose **PREMIUM**.
4.  Select "Afficher les vidéos accessibles" again -> You will now see ALL videos, including 4K content like "Avatar 2".

## 📂 Project Structure

```
TP5/
├── frontend/                  # React Application (Vite + Tailwind)
│   ├── src/
│   │   ├── components/        # UI Components
│   │   ├── pages/             # Route Pages (Login, Dashboard)
│   │   └── services/          # API Integration
│   └── ...
├── src/main/java/com/streaming/
│   ├── config/                # Spring Boot Configuration (CORS)
│   ├── controller/
│   │   ├── RestUserController.java    # REST API for User
│   │   ├── RestVideoController.java   # REST API for Video
│   │   ├── StreamingController.java   # CLI Controller
│   │   └── UserManagementController.java
│   ├── exception/
│   │   ├── UserAlreadyExistsException.java
│   │   └── UserNotFoundException.java
│   ├── factory/
│   │   └── SubscriptionFactory.java   # Factory for Plan creation
│   ├── model/
│   │   ├── BasicPlan.java
│   │   ├── FreePlan.java
│   │   ├── PlanType.java
│   │   ├── PremiumPlan.java
│   │   ├── Subscription.java
│   │   ├── User.java
│   │   └── Video.java
│   ├── repository/
│   │   ├── UserRepository.java        # In-memory User store
│   │   └── VideoRepository.java       # In-memory Video store
│   ├── service/
│   │   └── VideoService.java          # Video access logic
│   ├── view/
│   │   └── StreamingUI.java           # Console User Interface
│   └── Main.java                      # Console App Entry Point
├── pom.xml                            # Maven Dependencies
└── README.md
```

## 🧪 Testing Strategy

The `StreamingTest` class verifies:
*   **Factory Correctness**: Ensuring the right plan objects are created.
*   **Business Rules**:
    *   Duplicate user prevention.
    *   Correct video filtering based on subscription (Free vs Basic vs Premium).
    *   Exception mapping.

---
**Course**: POO AVANCÉE - Bachelor 2 - Informatique
