package com.streaming.repository;

import com.streaming.factory.SubscriptionFactory;
import com.streaming.model.PlanType;
import com.streaming.model.User;
import com.streaming.observer.ActivityLogger;
import com.streaming.observer.EmailNotifier;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    private final Map<String, User> users;
    private static final String CSV_FILE = "users.csv";
    
    public UserRepository() {
        this.users = new HashMap<>();
        loadFromCsv();
    }
    
    public void save(User user) {
        users.put(user.getId(), user);
        saveToCsv();
    }
    
    public Optional<User> findById(String id) {
        return Optional.ofNullable(users.get(id));
    }
    
    private void loadFromCsv() {
        Path path = Paths.get(CSV_FILE);
        if (!Files.exists(path)) return;

        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    String id = parts[0];
                    String email = parts[1];
                    String planStr = parts[2];
                    
                    try {
                        PlanType type = PlanType.valueOf(planStr);
                        User user = new User(id, email, SubscriptionFactory.create(type));
                        
                        // Attach default observers (Bonus 1)
                        user.addObserver(new EmailNotifier());
                        user.addObserver(new ActivityLogger());
                        
                        users.put(id, user);
                    } catch (IllegalArgumentException e) {
                        System.err.println("Skipping invalid user data: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading users from CSV: " + e.getMessage());
        }
    }

    private void saveToCsv() {
        try (BufferedWriter bw = Files.newBufferedWriter(Paths.get(CSV_FILE))) {
            for (User user : users.values()) {
                String line = String.format("%s;%s;%s", 
                    user.getId(), 
                    user.getEmail(), 
                    user.getSubscription().getType());
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving users to CSV: " + e.getMessage());
        }
    }
}
