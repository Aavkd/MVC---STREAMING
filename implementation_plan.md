# TP5 - Streaming MVC Platform Implementation Plan

Step-by-step execution roadmap for building a Java streaming platform with MVC architecture, Factory Pattern, and subscription-based video access.

---

## Project Structure

```
src/
├── main/java/com/streaming/
│   ├── model/              # Data layer
│   │   ├── PlanType.java
│   │   ├── Subscription.java
│   │   ├── FreePlan.java
│   │   ├── BasicPlan.java
│   │   ├── PremiumPlan.java
│   │   ├── User.java
│   │   └── Video.java
│   ├── factory/            # Factory Pattern
│   │   └── SubscriptionFactory.java
│   ├── repository/         # Data access
│   │   ├── UserRepository.java
│   │   └── VideoRepository.java
│   ├── service/            # Business logic
│   │   └── VideoService.java
│   ├── exception/          # Custom exceptions
│   │   ├── UserAlreadyExistsException.java
│   │   └── UserNotFoundException.java
│   ├── controller/         # MVC Controllers
│   │   ├── UserManagementController.java
│   │   └── StreamingController.java
│   ├── view/               # UI Layer
│   │   └── StreamingUI.java
│   └── Main.java           # Entry point
└── test/java/com/streaming/
    └── StreamingTest.java  # JUnit 5 tests
```

---

## Phase 1: Models & Enums

### Task 1.1: Create `PlanType.java` (Enum)
**Purpose:** Define the 3 subscription tiers  
**File:** `src/main/java/com/streaming/model/PlanType.java`

```java
public enum PlanType {
    FREE,
    BASIC,
    PREMIUM
}
```

**Dependencies:** None

---

### Task 1.2: Create `Subscription.java` (Interface)
**Purpose:** Contract for all subscription plans  
**File:** `src/main/java/com/streaming/model/Subscription.java`

Methods to declare:
- `PlanType getType();`
- `double getPrice();`
- `String getDescription();`

**Dependencies:** `PlanType`

---

### Task 1.3: Implement `FreePlan.java`
**Purpose:** Free tier implementation  
**File:** `src/main/java/com/streaming/model/FreePlan.java`

| Method | Return Value |
|--------|--------------|
| `getType()` | `PlanType.FREE` |
| `getPrice()` | `0.0` |
| `getDescription()` | "Accès limité - Contenu gratuit uniquement" |

**Dependencies:** `Subscription`, `PlanType`

---

### Task 1.4: Implement `BasicPlan.java`
**Purpose:** Basic tier implementation  
**File:** `src/main/java/com/streaming/model/BasicPlan.java`

| Method | Return Value |
|--------|--------------|
| `getType()` | `PlanType.BASIC` |
| `getPrice()` | `9.99` |
| `getDescription()` | "Accès standard - Contenu Free et Basic" |

**Dependencies:** `Subscription`, `PlanType`

---

### Task 1.5: Implement `PremiumPlan.java`
**Purpose:** Premium tier implementation  
**File:** `src/main/java/com/streaming/model/PremiumPlan.java`

| Method | Return Value |
|--------|--------------|
| `getType()` | `PlanType.PREMIUM` |
| `getPrice()` | `15.99` |
| `getDescription()` | "Accès complet - Tout le catalogue en 4K" |

**Dependencies:** `Subscription`, `PlanType`

---

### Task 1.6: Create `User.java`
**Purpose:** User entity with subscription  
**File:** `src/main/java/com/streaming/model/User.java`

Attributes:
- `String id`
- `String email`
- `Subscription subscription`

Methods:
- Constructor `User(String id, String email, Subscription subscription)`
- Getters: `getId()`, `getEmail()`, `getSubscription()`
- Setter: `setSubscription(Subscription subscription)`

**Dependencies:** `Subscription`

---

### Task 1.7: Create `Video.java`
**Purpose:** Video entity with access level  
**File:** `src/main/java/com/streaming/model/Video.java`

Attributes:
- `String id`
- `String title`
- `String quality`
- `PlanType requiredPlan`

Methods:
- Constructor with all attributes
- Getters for all attributes
- `toString()` for readable output

**Dependencies:** `PlanType`

---

## Phase 2: Patterns & Services

### Task 2.1: Create `SubscriptionFactory.java`
**Purpose:** Centralized factory for subscription creation  
**File:** `src/main/java/com/streaming/factory/SubscriptionFactory.java`

```java
public class SubscriptionFactory {
    public static Subscription create(PlanType type) {
        return switch (type) {
            case FREE -> new FreePlan();
            case BASIC -> new BasicPlan();
            case PREMIUM -> new PremiumPlan();
            default -> throw new IllegalArgumentException("Unknown plan type: " + type);
        };
    }
}
```

**Dependencies:** `PlanType`, `Subscription`, `FreePlan`, `BasicPlan`, `PremiumPlan`

---

### Task 2.2: Create `VideoRepository.java`
**Purpose:** In-memory video storage  
**File:** `src/main/java/com/streaming/repository/VideoRepository.java`

Initialize with 6 test videos:

| ID | Title | Quality | Required Plan |
|----|-------|---------|---------------|
| V1 | Breaking Bad | 480p | FREE |
| V2 | The Crown | 720p | BASIC |
| V3 | Stranger Things | 1080p | BASIC |
| V4 | The Midnight Club | 4K | PREMIUM |
| V5 | Narcos | 480p | FREE |
| V6 | Avatar 2 | 4K | PREMIUM |

Methods:
- `List<Video> findAll()`
- `List<Video> findByPlan(PlanType plan)` - filter videos accessible to plan

**Access Logic:**
- FREE → only FREE videos
- BASIC → FREE + BASIC videos
- PREMIUM → ALL videos

**Dependencies:** `Video`, `PlanType`

---

### Task 2.3: Create `UserRepository.java`
**Purpose:** In-memory user storage  
**File:** `src/main/java/com/streaming/repository/UserRepository.java`

Attributes:
- `Map<String, User> users`

Methods:
- `void save(User user)`
- `Optional<User> findById(String id)`

**Dependencies:** `User`

---

### Task 2.4: Create `VideoService.java`
**Purpose:** Business logic for video access  
**File:** `src/main/java/com/streaming/service/VideoService.java`

Constructor injection: `VideoRepository`

Methods:
- `List<Video> getAllVideos()`
- `List<Video> getAccessibleVideos(User user)` - uses user's subscription to filter

**Dependencies:** `VideoRepository`, `User`, `Video`

---

## Phase 3: Exceptions

### Task 3.1: Create `UserAlreadyExistsException.java`
**Purpose:** Thrown when creating duplicate user  
**File:** `src/main/java/com/streaming/exception/UserAlreadyExistsException.java`

```java
public class UserAlreadyExistsException extends Exception {
    public UserAlreadyExistsException(String message) {
        super(message);
    }
}
```

---

### Task 3.2: Create `UserNotFoundException.java`
**Purpose:** Thrown when user lookup fails  
**File:** `src/main/java/com/streaming/exception/UserNotFoundException.java`

```java
public class UserNotFoundException extends Exception {
    public UserNotFoundException(String message) {
        super(message);
    }
}
```

---

## Phase 4: Controllers

### Task 4.1: Create `UserManagementController.java`
**Purpose:** All user-related operations  
**File:** `src/main/java/com/streaming/controller/UserManagementController.java`

Constructor injection: `UserRepository`

Methods:
| Method | Description |
|--------|-------------|
| `createUser(String id, String email, Subscription subscription)` | Create user, throw `UserAlreadyExistsException` if exists |
| `getUser(String id)` | Return user, throw `UserNotFoundException` if not found |
| `changePlan(String userId, Subscription newPlan)` | Update user's subscription |

**Dependencies:** `UserRepository`, `User`, `Subscription`, both exceptions

---

### Task 4.2: Create `StreamingController.java`
**Purpose:** Streaming orchestration & session management  
**File:** `src/main/java/com/streaming/controller/StreamingController.java`

Constructor injection: `VideoService`, `UserManagementController`

Attributes:
- `User currentUser` (session state)

Methods:
| Method | Description |
|--------|-------------|
| `createAndSetCurrentUser(String id, String email, Subscription sub)` | Create user via `UserManagementController`, set as current |
| `getCurrentUser()` | Return current user |
| `getAllVideos()` | Delegate to `VideoService` |
| `getAccessibleVideos()` | Get videos for current user via `VideoService` |

**Dependencies:** `VideoService`, `UserManagementController`, `User`

---

## Phase 5: View

### Task 5.1: Create `StreamingUI.java`
**Purpose:** Console UI - no business logic  
**File:** `src/main/java/com/streaming/view/StreamingUI.java`

Constructor injection: `StreamingController`

Main method: `start()`
1. Display welcome message
2. Prompt user creation (id, email, plan choice)
3. Run menu loop

Menu Options:
```
1. Afficher toutes les vidéos
2. Afficher les vidéos accessibles
3. Afficher mon abonnement
4. Changer de plan
5. Quitter
```

Private helper methods for each option.

**Dependencies:** `StreamingController`, `Scanner`

---

## Phase 6: Main Entry Point

### Task 6.1: Create `Main.java`
**Purpose:** Bootstrap application with DI  
**File:** `src/main/java/com/streaming/Main.java`

Initialization order (dependency injection):
```java
1. VideoRepository videoRepo = new VideoRepository();
2. UserRepository userRepo = new UserRepository();
3. VideoService videoService = new VideoService(videoRepo);
4. UserManagementController userController = new UserManagementController(userRepo);
5. StreamingController streamingController = new StreamingController(videoService, userController);
6. StreamingUI ui = new StreamingUI(streamingController);
7. ui.start();
```

---

## Phase 7: JUnit Tests

### Task 7.1: Add JUnit 5 dependency to `pom.xml`

```xml
<dependencies>
    <dependency>
        <groupId>org.junit.jupiter</groupId>
        <artifactId>junit-jupiter</artifactId>
        <version>5.10.0</version>
        <scope>test</scope>
    </dependency>
</dependencies>
```

---

### Task 7.2: Create `StreamingTest.java`
**Purpose:** Minimum 7 unit tests  
**File:** `src/test/java/com/streaming/StreamingTest.java`

| Test | Description |
|------|-------------|
| `testFactoryCreatesFree()` | `SubscriptionFactory.create(FREE)` returns `FreePlan` |
| `testFactoryCreatesBasic()` | `SubscriptionFactory.create(BASIC)` returns `BasicPlan` |
| `testFactoryCreatesPremium()` | `SubscriptionFactory.create(PREMIUM)` returns `PremiumPlan` |
| `testUserCreation()` | Create user via controller, verify exists |
| `testUserAlreadyExists()` | Create duplicate → throws `UserAlreadyExistsException` |
| `testUserNotFound()` | Get non-existent user → throws `UserNotFoundException` |
| `testAccessibleVideosFree()` | FREE user sees only 2 videos (V1, V5) |
| `testAccessibleVideosBasic()` | BASIC user sees 4 videos (V1, V2, V3, V5) |
| `testAccessibleVideosPremium()` | PREMIUM user sees all 6 videos |

---

## Dependency Graph

```mermaid
graph TD
    subgraph Model
        PT[PlanType]
        S[Subscription]
        FP[FreePlan] --> S
        BP[BasicPlan] --> S
        PP[PremiumPlan] --> S
        FP --> PT
        BP --> PT
        PP --> PT
        U[User] --> S
        V[Video] --> PT
    end

    subgraph Factory
        SF[SubscriptionFactory] --> S
        SF --> FP
        SF --> BP
        SF --> PP
    end

    subgraph Repository
        UR[UserRepository] --> U
        VR[VideoRepository] --> V
        VR --> PT
    end

    subgraph Service
        VS[VideoService] --> VR
        VS --> U
    end

    subgraph Exception
        UAE[UserAlreadyExistsException]
        UNF[UserNotFoundException]
    end

    subgraph Controller
        UMC[UserManagementController] --> UR
        UMC --> UAE
        UMC --> UNF
        SC[StreamingController] --> VS
        SC --> UMC
    end

    subgraph View
        UI[StreamingUI] --> SC
    end

    Main --> VR
    Main --> UR
    Main --> VS
    Main --> UMC
    Main --> SC
    Main --> UI
```

---

## Verification Plan

### Automated Tests

Run all JUnit tests:
```bash
mvn test
```

Expected: All 9 tests pass (7 required + 2 bonus factory tests)

### Manual Verification

1. **Run the application:**
   ```bash
   mvn compile exec:java -Dexec.mainClass="com.streaming.Main"
   ```

2. **Test flow:**
   - Create user with FREE plan
   - View all videos → should show 6 videos
   - View accessible videos → should show only 2 (Breaking Bad, Narcos)
   - View subscription → should show FREE, 0€, description
   - Change to PREMIUM
   - View accessible videos → should show all 6

---

## Execution Order

> [!IMPORTANT]
> Each phase builds on the previous. Complete tasks in order within each phase.

| Phase | Tasks | Est. Files | Status |
|-------|-------|------------|--------|
| 1 | Models & Enums | 7 files | ✅ Completed |
| 2 | Patterns & Services | 4 files | ✅ Completed |
| 3 | Exceptions | 2 files | ✅ Completed |
| 4 | Controllers | 2 files | ✅ Completed |
| 5 | View | 1 file | ✅ Completed |
| 6 | Main | 1 file | ✅ Completed |
| 7 | Tests | 1 file + pom.xml update | ✅ Completed |

**Total: 18 files to create**

---

## Bonus Tasks (Optional)

### Bonus 1: Observer Pattern
**Goal:** Implement a notification system when a user changes their plan using the Observer Pattern.

**Components:**
1. **Interfaces:**
   - `PlanObserver`: Interface with `update(User user, PlanType oldPlan, PlanType newPlan)`
   - `Subject` (optional, can be implicit in User): Methods to `addObserver`, `removeObserver`, `notifyObservers`.

2. **Concrete Observers:**
   - `EmailNotifier`: Prints simulating an email notification.
   - `ActivityLogger`: Logs the plan change event.

3. **Modifications to `User.java`:**
   - Add list of observers: `List<PlanObserver> observers`
   - Implement `addObserver(PlanObserver o)` and `removeObserver(PlanObserver o)`
   - Modify `setSubscription(Subscription newSubscription)` to:
     - Capture `oldPlan = this.subscription.getType()`
     - Update subscription
     - Call `notifyObservers(this, oldPlan, newSubscription.getType())`

4. **Integration:**
   - In `UserManagementController.createUser`, attach default observers (`EmailNotifier`, `ActivityLogger`) to the new user.
   - Ideally, when loading users from CSV (Bonus 2), we also attach these observers.

#### Task B1.1: Create `PlanObserver.java`
**File:** `src/main/java/com/streaming/observer/PlanObserver.java`
```java
public interface PlanObserver {
    void update(User user, PlanType oldPlan, PlanType newPlan);
}
```

#### Task B1.2: Implement `EmailNotifier.java`
**File:** `src/main/java/com/streaming/observer/EmailNotifier.java`
- Prints: "Envoi d'un email à [email]: Votre plan a changé de [old] à [new]."

#### Task B1.3: Update `User.java` (Subject)
- Add `List<PlanObserver> observers = new ArrayList<>();`
- Add `addObserver`, `removeObserver`
- Update `setSubscription`:
  ```java
  public void setSubscription(Subscription newSubscription) {
      PlanType oldType = (this.subscription != null) ? this.subscription.getType() : null;
      this.subscription = newSubscription;
      notifyObservers(oldType, newSubscription.getType());
  }
  ```

#### Task B1.4: Update `UserManagementController`
- In `createUser`, attach `new EmailNotifier()` to the created user.

---

### Bonus 2: CSV Persistence
**Goal:** Persist user data to a CSV file to survive application restarts.

**Format:** `users.csv`
```csv
id;email;planType
u1;alice@example.com;PREMIUM
u2;bob@mail.com;FREE
```

#### Task B2.1: Update `UserRepository.java`
- Add `private static final String CSV_FILE = "users.csv";`
- **Load on Startup:** In constructor, check if file exists. If so, read line by line.
  - Parse `id`, `email`, `planType` (String).
  - Use `SubscriptionFactory.create(PlanType.valueOf(planStr))` to get subscription.
  - Create `User` object.
  - **Important:** Attach default Observers (from Bonus 1) here too!
  - Put into `users` map.
- **Save on Change:**
  - Create helper `private void saveToCsv()`
  - Iterate `users.values()`, write line: `id + ";" + email + ";" + subscription.getType()`
  - Call `saveToCsv()` at the end of `save(User user)` method.
  - **Note:** Since `changePlan` modifies the user in memory, we need to ensure the repository is updated.
    - `UserManagementController.changePlan` calls `user.setSubscription`.
    - `UserRepository` might need an `update(User)` method to trigger the CSV save?
    - OR `UserManagementController` calls `userRepo.save(user)` after modifying it. (Current `save` is `put` which overwrites, so that works, just need to make sure `save` calls `saveToCsv`).

#### Task B2.2: Verify via Main
- Run app, create user, exit.
- Restart app, check if user exists.

