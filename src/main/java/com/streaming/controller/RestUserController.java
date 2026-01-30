package com.streaming.controller;

import com.streaming.exception.UserAlreadyExistsException;
import com.streaming.exception.UserNotFoundException;
import com.streaming.factory.SubscriptionFactory;
import com.streaming.model.PlanType;
import com.streaming.model.Subscription;
import com.streaming.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class RestUserController {

    private final UserManagementController userController;

    public RestUserController(UserManagementController userController) {
        this.userController = userController;
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody CreateUserRequest request) {
        try {
            Subscription subscription = SubscriptionFactory.create(PlanType.valueOf(request.planType));
            User user = userController.createUser(request.id, request.email, subscription);
            return new ResponseEntity<>(user, HttpStatus.CREATED);
        } catch (UserAlreadyExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Invalid plan type", HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable String id) {
        try {
            User user = userController.getUser(id);
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (UserNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}/plan")
    public ResponseEntity<?> updatePlan(@PathVariable String id, @RequestBody Map<String, String> body) {
        try {
            String newPlanType = body.get("planType");
            if (newPlanType == null) {
                return new ResponseEntity<>("Missing planType", HttpStatus.BAD_REQUEST);
            }
            Subscription newPlan = SubscriptionFactory.create(PlanType.valueOf(newPlanType));
            userController.changePlan(id, newPlan);
            return new ResponseEntity<>(userController.getUser(id), HttpStatus.OK);
        } catch (UserNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>("Invalid plan type", HttpStatus.BAD_REQUEST);
        }
    }

    // DTO for User Creation
    public static class CreateUserRequest {
        public String id;
        public String email;
        public String planType;
    }
}
