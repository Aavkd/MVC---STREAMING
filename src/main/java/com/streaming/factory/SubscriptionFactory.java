package com.streaming.factory;

import com.streaming.model.*;

public class SubscriptionFactory {
    
    public static Subscription create(PlanType type) {
        return switch (type) {
            case FREE -> new FreePlan();
            case BASIC -> new BasicPlan();
            case PREMIUM -> new PremiumPlan();
        };
    }
}
