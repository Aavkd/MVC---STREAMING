package com.streaming;

import com.streaming.factory.SubscriptionFactory;
import com.streaming.model.PlanType;
import com.streaming.model.Subscription;
import com.streaming.model.User;
import com.streaming.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

public class BonusTest {

    @Test
    public void testObserverNotification() {
        Subscription free = SubscriptionFactory.create(PlanType.FREE);
        Subscription basic = SubscriptionFactory.create(PlanType.BASIC);
        User user = new User("obs1", "test@obs.com", free);

        AtomicBoolean notified = new AtomicBoolean(false);
        user.addObserver((u, oldPlan, newPlan) -> {
            if (oldPlan == PlanType.FREE && newPlan == PlanType.BASIC) {
                notified.set(true);
            }
        });

        user.setSubscription(basic);
        Assertions.assertTrue(notified.get(), "Observer should be notified of plan change");
    }

    @Test
    public void testCsvPersistence() {
        // Clear file if exists
        File file = new File("users.csv");
        if(file.exists()) file.delete();

        UserRepository repo1 = new UserRepository();
        User u1 = new User("csv1", "csv@test.com", SubscriptionFactory.create(PlanType.PREMIUM));
        repo1.save(u1);

        // Create new repo instance - should load from file
        UserRepository repo2 = new UserRepository();
        User loaded = repo2.findById("csv1").orElse(null);

        Assertions.assertNotNull(loaded, "User should be loaded from CSV");
        Assertions.assertEquals("csv@test.com", loaded.getEmail());
        Assertions.assertEquals(PlanType.PREMIUM, loaded.getSubscription().getType());
        
        // Cleanup
        file.delete();
    }
}
