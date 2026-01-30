package com.streaming.observer;

import com.streaming.model.PlanType;
import com.streaming.model.User;

public interface PlanObserver {
    void update(User user, PlanType oldPlan, PlanType newPlan);
}
