package com.streaming.observer;

import com.streaming.model.PlanType;
import com.streaming.model.User;

public class EmailNotifier implements PlanObserver {
    @Override
    public void update(User user, PlanType oldPlan, PlanType newPlan) {
        System.out.println("📧 [EmailNotifier] Envoi d'un email à " + user.getEmail() + 
                           ": Votre plan a changé de " + (oldPlan != null ? oldPlan : "Aucun") + 
                           " à " + newPlan);
    }
}
