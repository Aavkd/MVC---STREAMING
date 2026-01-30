package com.streaming.model;

public class User {
    private String id;
    private String email;
    private Subscription subscription;
    
    public User(String id, String email, Subscription subscription) {
        this.id = id;
        this.email = email;
        this.subscription = subscription;
    }
    
    public String getId() {
        return id;
    }
    
    public String getEmail() {
        return email;
    }
    
    public Subscription getSubscription() {
        return subscription;
    }
    
    public void setSubscription(Subscription subscription) {
        this.subscription = subscription;
    }
}
