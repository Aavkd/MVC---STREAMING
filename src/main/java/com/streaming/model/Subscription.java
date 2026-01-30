package com.streaming.model;

public interface Subscription {
    PlanType getType();
    double getPrice();
    String getDescription();
}
