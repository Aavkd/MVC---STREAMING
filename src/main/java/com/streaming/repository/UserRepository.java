package com.streaming.repository;

import com.streaming.model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    private final Map<String, User> users;
    
    public UserRepository() {
        this.users = new HashMap<>();
    }
    
    public void save(User user) {
        users.put(user.getId(), user);
    }
    
    public Optional<User> findById(String id) {
        return Optional.ofNullable(users.get(id));
    }
}
