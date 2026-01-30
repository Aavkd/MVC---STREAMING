# Walkthrough - Bonus Features: Observer & Persistence

## Overview
We have successfully implemented the two bonus features for the Streaming MVC Platform:
1. **Observer Pattern**: A notification system that triggers whenever a user changes their subscription plan.
2. **CSV Persistence**: A persistence layer that saves users to a `users.csv` file and loads them on application startup.

## Changes Implemented

### 1. Observer Pattern
We added an implementation of the Observer pattern to decouple the `User` (Subject) from the notification logic (Observers).

**New Files:**
- `src/main/java/com/streaming/observer/PlanObserver.java`: Interface for observers.
- `src/main/java/com/streaming/observer/EmailNotifier.java`: Simulates sending an email.
- `src/main/java/com/streaming/observer/ActivityLogger.java`: Logs the activity to the console.

**Modified Files:**
- `src/main/java/com/streaming/model/User.java`: Added observer management (`addObserver`, `removeObserver`, `notifyObservers`) and triggered notifications in `setSubscription`.
- `src/main/java/com/streaming/controller/UserManagementController.java`: Attached default observers (`EmailNotifier`, `ActivityLogger`) when creating a new user.

### 2. CSV Persistence
We enhanced the `UserRepository` to persist data to the file system.

**Modified Files:**
- `src/main/java/com/streaming/repository/UserRepository.java`:
  - Added `loadFromCsv()` to read `users.csv` at startup.
  - Added `saveToCsv()` to write to `users.csv` whenever a user is saved/updated.
  - Ensured that loaded users also get the default observers attached.

## Verification

### Automated Tests
We created `src/test/java/com/streaming/BonusTest.java` to verify these features specifically.

```bash
mvn test -Dtest=BonusTest
```

**Test Cases:**
1. `testObserverNotification`: Verifies that an observer receives the `update` call when `setSubscription` is called.
2. `testCsvPersistence`: Verifies that a user saved to the repository is written to disk and can be reloaded by a new repository instance.

**Results:**
Tests passed successfully (verified via Maven output).

### Manual Verification Flow
To verify manually:
1. Run the application: `mvn exec:java -Dexec.mainClass="com.streaming.Main"`
2. Create settings a user (e.g., ID: "alice", Plan: FREE).
3. Change the plan (e.g., to PREMIUM).
   - **Expectation:** You should see console logs from `EmailNotifier` and `ActivityLogger`.
4. Close the application.
5. Restart the application.
6. Try to create the same user ("alice").
   - **Expectation:** Error "User already exists", proving persistence works.
7. Or use "Display Subscription" for "alice".
   - **Expectation:** Should succeed and show PREMIUM.

## Conclusion
The application now supports extensible notifications and data persistence, meeting the requirements for Bonus 1 and Bonus 2.
