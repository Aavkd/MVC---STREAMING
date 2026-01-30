package com.streaming.observer;

import com.streaming.model.PlanType;
import com.streaming.model.User;

public class ActivityLogger implements PlanObserver {
    @Override
    public void update(User user, PlanType oldPlan, PlanType newPlan) {
        System.out.println("📝 [ActivityLogger] User " + user.getId() + 
                           " changed subscription from " + (oldPlan != null ? oldPlan : "New") + 
                           " to " + newPlan);
    }
}
