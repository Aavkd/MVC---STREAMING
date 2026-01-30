package com.streaming.model;

public class FreePlan implements Subscription {
    
    @Override
    public PlanType getType() {
        return PlanType.FREE;
    }
    
    @Override
    public double getPrice() {
        return 0.0;
    }
    
    @Override
    public String getDescription() {
        return "Accès limité - Contenu gratuit uniquement";
    }
}
