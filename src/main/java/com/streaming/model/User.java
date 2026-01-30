package com.streaming.model;

import com.streaming.observer.PlanObserver;
import java.util.ArrayList;
import java.util.List;

public class User {
    private String id;
    private String email;
    private Subscription subscription;
    private List<PlanObserver> observers = new ArrayList<>();
    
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
    
    public void setSubscription(Subscription newSubscription) {
        PlanType oldPlan = (this.subscription != null) ? this.subscription.getType() : null;
        this.subscription = newSubscription;
        notifyObservers(oldPlan, newSubscription.getType());
    }
    
    public void addObserver(PlanObserver observer) {
        observers.add(observer);
    }
    
    public void removeObserver(PlanObserver observer) {
        observers.remove(observer);
    }
    
    private void notifyObservers(PlanType oldPlan, PlanType newPlan) {
        for (PlanObserver observer : observers) {
            observer.update(this, oldPlan, newPlan);
        }
    }
}
