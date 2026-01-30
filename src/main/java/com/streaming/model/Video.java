package com.streaming.model;

public class Video {
    private String id;
    private String title;
    private String quality;
    private PlanType requiredPlan;
    
    public Video(String id, String title, String quality, PlanType requiredPlan) {
        this.id = id;
        this.title = title;
        this.quality = quality;
        this.requiredPlan = requiredPlan;
    }
    
    public String getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getQuality() {
        return quality;
    }
    
    public PlanType getRequiredPlan() {
        return requiredPlan;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - Requis: %s", id, title, quality, requiredPlan);
    }
}
