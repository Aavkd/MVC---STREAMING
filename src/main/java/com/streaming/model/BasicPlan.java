package com.streaming.model;

public class BasicPlan implements Subscription {
    
    @Override
    public PlanType getType() {
        return PlanType.BASIC;
    }
    
    @Override
    public double getPrice() {
        return 9.99;
    }
    
    @Override
    public String getDescription() {
        return "Accès standard - Contenu Free et Basic";
    }
}
