package com.streaming.controller;

import com.streaming.exception.UserAlreadyExistsException;
import com.streaming.exception.UserNotFoundException;
import com.streaming.model.Subscription;
import com.streaming.model.User;
import com.streaming.repository.UserRepository;

import org.springframework.stereotype.Service;

@Service
public class UserManagementController {
    private final UserRepository userRepository;
    
    public UserManagementController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public User createUser(String id, String email, Subscription subscription) throws UserAlreadyExistsException {
        if (userRepository.findById(id).isPresent()) {
            throw new UserAlreadyExistsException("Un utilisateur avec l'ID '" + id + "' existe déjà.");
        }
        User user = new User(id, email, subscription);
        userRepository.save(user);
        return user;
    }
    
    public User getUser(String id) throws UserNotFoundException {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Utilisateur avec l'ID '" + id + "' non trouvé."));
    }
    
    public void changePlan(String userId, Subscription newPlan) throws UserNotFoundException {
        User user = getUser(userId);
        user.setSubscription(newPlan);
        userRepository.save(user);
    }
}
