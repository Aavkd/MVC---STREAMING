package com.streaming.model;

public class PremiumPlan implements Subscription {
    
    @Override
    public PlanType getType() {
        return PlanType.PREMIUM;
    }
    
    @Override
    public double getPrice() {
        return 15.99;
    }
    
    @Override
    public String getDescription() {
        return "Accès complet - Tout le catalogue en 4K";
    }
}
