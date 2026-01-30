# Frontend & Modernization Roadmap

This roadmap outlines the steps to transform the current console-based Java application into a modern, full-stack web application featuring a sleek **Glassmorphism** design.

## 🏗 Architecture Overview

We will transition from a **Monolithic Console App** to a **Client-Server Architecture**.

*   **Backend**: Java (Existing Logic) wrapped in **Spring Boot** to expose a REST API.
*   **Frontend**: **React** (Vite) + **Tailwind CSS** for the UI.
*   **Communication**: REST over HTTP (JSON).

---

## Phase 1: Backend Modernization (Spring Boot)

**Goal**: Expose the existing business logic (`Service`, `Repository`) as a REST API.

### Task 1.1: Add Spring Boot Dependencies
**File**: `pom.xml`
*   **Action**: Add `spring-boot-starter-web` and `spring-boot-starter-test` dependencies.
*   **Purpose**: Enable REST controller support and embedded Tomcat server.

### Task 1.2: Create Application Entry Point
**File**: `src/main/java/com/streaming/StreamingApplication.java`
*   **Action**: Create a class annotated with `@SpringBootApplication` and a `main` method calling `SpringApplication.run()`.
*   **Note**: This replaces the console `Main.java` for the web version.

### Task 1.3: Configure Dependency Injection (Spring Beans)
**Files**: Modify existing Service and Repository classes.
*   **Action**: Annotate `UserRepository`, `VideoRepository`, `VideoService` with `@Service` or `@Repository`.
*   **Alternative**: Use a `@Configuration` class to define beans if we want to keep domain classes pure (Recommended for strict Clean Arch).

### Task 1.4: Refactor Controllers to REST
**File**: `src/main/java/com/streaming/controller/RestUserController.java` (New)
*   **Endianpoints**:
    *   `POST /api/users` (Create User)
    *   `GET /api/users/{id}` (Get User Details)
    *   `PUT /api/users/{id}/plan` (Change Plan)
*   **Validation**: Ensure JSON responses return correct HTTP codes (200, 201, 404, 409).

**File**: `src/main/java/com/streaming/controller/RestVideoController.java` (New)
*   **Endpoints**:
    *   `GET /api/videos` (Get All Videos)
    *   `GET /api/videos/accessible?userId={id}` (Get Accessible Videos)

### Task 1.5: Enable CORS
**File**: `src/main/java/com/streaming/config/WebConfig.java`
*   **Action**: Allow requests from `http://localhost:5173` (Vite default).
*   **Purpose**: Allow Frontend to talk to Backend.

---

## Phase 2: Frontend Setup & Design System

**Goal**: Initialize the React app and establish the "Glassmorphism" aesthetic.

### Task 2.1: Initialize Project
**Command**: `npm create vite@latest frontend -- --template react`
**Files**: `frontend/` directory.

### Task 2.2: Install Tailwind CSS
**Action**: Install Tailwind and configure `tailwind.config.js`.
**Purpose**: Utility-first styling.

### Task 2.3: Define Glassmorphism Design Tokens
**File**: `frontend/src/index.css`
*   **Action**: Add custom utility classes for glass effects.
    ```css
    .glass {
        background: rgba(255, 255, 255, 0.1);
        backdrop-filter: blur(10px);
        border: 1px solid rgba(255, 255, 255, 0.2);
        box-shadow: 0 4px 30px rgba(0, 0, 0, 0.1);
    }
    .neon-text {
        text-shadow: 0 0 10px rgba(255, 255, 255, 0.7);
    }
    ```
*   **Palette**: Deep dark backgrounds (Navy/Black) with vibrant gradients (Purple/Cyan blobs) for the implementation of the "Modern, Lively" look.

---

## Phase 3: Frontend Implementation

### Task 3.1: API Service Layer
**File**: `frontend/src/services/api.js`
*   **Action**: Create functions to `fetch` data from `http://localhost:8080/api`.
    *   `createUser(user)`
    *   `getVideos(userId)`
    *   `upgradePlan(userId, plan)`

### Task 3.2: Login / Registration Page
**File**: `frontend/src/pages/Login.jsx`
*   **UI**: A centered Glass card floating over an animated gradient background.
*   **Inputs**: Username, Email.
*   **Action**: Calls `createUser`. On success, stores `userId` in Context/LocalStorage and redirects to Dashboard.

### Task 3.3: Dashboard (Video Catalogue)
**File**: `frontend/src/pages/Dashboard.jsx`
*   **UI**:
    *   **Navbar**: Glass strip at top showing User info & Current Plan.
    *   **Hero Section**: "Featured" video (e.g., Avatar 2) with a glow effect.
    *   **Grid**: Cards for each video.
        *   **Locked Videos**: Dimmed with a "Lock" icon and "Upgrade to Watch" overlay.
        *   **Unlocked Videos**: Play button hover effect.

### Task 3.4: Subscription Management Modal
**File**: `frontend/src/components/PlanSelector.jsx`
*   **UI**: 3 Vertical Cards (Free, Basic, Premium).
    *   Current plan highlighted.
    *   Hover effects: Scale up + reduced blur.
    *   Pricing highlighted with neon colors.
*   **Action**: Clicking a new plan calls `upgradePlan` and refreshes the Dashboard.

---

## Phase 4: Validation & Polish

### Task 4.1: Manual Usage Verification
1.  **Flow**: Register -> See Limited Videos -> Upgrade Plan -> See All Videos.
2.  **Visual Check**: Verify Glassmorphism (blur effects) works on all browsers. Ensure text is readable against the background.

### Task 4.2: Component Testing
*   **Tool**: Vitest.
*   **Test**: Verify that the "Locked" state appears correctly for Premium videos when user is on Free plan.

---

## Dependencies Summary

**Backend**
*   `org.springframework.boot:spring-boot-starter-web` (REST)
*   `org.projectlombok:lombok` (Optional, for reducing boilerplate)

**Frontend**
*   `react`, `react-dom`
*   `tailwindcss`, `postcss`, `autoprefixer`
*   `framer-motion` (For "Lively" animations and smooth transitions)
*   `lucide-react` (For sleek icons)

---

## Execution Hints for the Agent
*   **Do not delete the Console App code**. The Web version can coexist or extend existing classes.
*   **Focus on Visuals**: The user requested "Modern & Lively". Use `framer-motion` for page transitions and card hover states.
