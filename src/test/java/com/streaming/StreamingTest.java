package com.streaming;

import com.streaming.controller.StreamingController;
import com.streaming.controller.UserManagementController;
import com.streaming.exception.UserAlreadyExistsException;
import com.streaming.exception.UserNotFoundException;
import com.streaming.factory.SubscriptionFactory;
import com.streaming.model.*;
import com.streaming.repository.UserRepository;
import com.streaming.repository.VideoRepository;
import com.streaming.service.VideoService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StreamingTest {

    private UserRepository userRepository;
    private VideoRepository videoRepository;
    private VideoService videoService;
    private UserManagementController userController;
    private StreamingController streamingController;

    @BeforeEach
    void setUp() {
        userRepository = new UserRepository();
        videoRepository = new VideoRepository();
        videoService = new VideoService(videoRepository);
        userController = new UserManagementController(userRepository);
        streamingController = new StreamingController(videoService, userController);
    }

    // =========================================================================
    // Factory Tests
    // =========================================================================

    @Test
    @DisplayName("Factory creates FreePlan for FREE type")
    void testFactoryCreatesFree() {
        Subscription subscription = SubscriptionFactory.create(PlanType.FREE);

        assertNotNull(subscription);
        assertInstanceOf(FreePlan.class, subscription);
        assertEquals(PlanType.FREE, subscription.getType());
        assertEquals(0.0, subscription.getPrice());
    }

    @Test
    @DisplayName("Factory creates BasicPlan for BASIC type")
    void testFactoryCreatesBasic() {
        Subscription subscription = SubscriptionFactory.create(PlanType.BASIC);

        assertNotNull(subscription);
        assertInstanceOf(BasicPlan.class, subscription);
        assertEquals(PlanType.BASIC, subscription.getType());
        assertEquals(9.99, subscription.getPrice());
    }

    @Test
    @DisplayName("Factory creates PremiumPlan for PREMIUM type")
    void testFactoryCreatesPremium() {
        Subscription subscription = SubscriptionFactory.create(PlanType.PREMIUM);

        assertNotNull(subscription);
        assertInstanceOf(PremiumPlan.class, subscription);
        assertEquals(PlanType.PREMIUM, subscription.getType());
        assertEquals(15.99, subscription.getPrice());
    }

    // =========================================================================
    // User Management Tests
    // =========================================================================

    @Test
    @DisplayName("Create user via controller and verify exists")
    void testUserCreation() throws UserAlreadyExistsException, UserNotFoundException {
        Subscription freePlan = SubscriptionFactory.create(PlanType.FREE);
        User created = userController.createUser("U1", "test@example.com", freePlan);

        assertNotNull(created);
        assertEquals("U1", created.getId());
        assertEquals("test@example.com", created.getEmail());

        // Verify user can be retrieved
        User retrieved = userController.getUser("U1");
        assertEquals(created.getId(), retrieved.getId());
    }

    @Test
    @DisplayName("Creating duplicate user throws UserAlreadyExistsException")
    void testUserAlreadyExists() throws UserAlreadyExistsException {
        Subscription freePlan = SubscriptionFactory.create(PlanType.FREE);
        userController.createUser("U1", "first@example.com", freePlan);

        assertThrows(UserAlreadyExistsException.class, () -> {
            userController.createUser("U1", "second@example.com", freePlan);
        });
    }

    @Test
    @DisplayName("Getting non-existent user throws UserNotFoundException")
    void testUserNotFound() {
        assertThrows(UserNotFoundException.class, () -> {
            userController.getUser("NONEXISTENT");
        });
    }

    // =========================================================================
    // Video Access Tests
    // =========================================================================

    @Test
    @DisplayName("FREE user sees only 2 videos (V1, V5)")
    void testAccessibleVideosFree() throws UserAlreadyExistsException {
        Subscription freePlan = SubscriptionFactory.create(PlanType.FREE);
        streamingController.createAndSetCurrentUser("U1", "free@example.com", freePlan);

        List<Video> accessibleVideos = streamingController.getAccessibleVideos();

        assertEquals(2, accessibleVideos.size());
        assertTrue(accessibleVideos.stream().allMatch(v -> v.getRequiredPlan() == PlanType.FREE));
    }

    @Test
    @DisplayName("BASIC user sees 4 videos (FREE + BASIC)")
    void testAccessibleVideosBasic() throws UserAlreadyExistsException {
        Subscription basicPlan = SubscriptionFactory.create(PlanType.BASIC);
        streamingController.createAndSetCurrentUser("U2", "basic@example.com", basicPlan);

        List<Video> accessibleVideos = streamingController.getAccessibleVideos();

        assertEquals(4, accessibleVideos.size());
        assertTrue(accessibleVideos.stream()
                .allMatch(v -> v.getRequiredPlan() == PlanType.FREE || v.getRequiredPlan() == PlanType.BASIC));
    }

    @Test
    @DisplayName("PREMIUM user sees all 6 videos")
    void testAccessibleVideosPremium() throws UserAlreadyExistsException {
        Subscription premiumPlan = SubscriptionFactory.create(PlanType.PREMIUM);
        streamingController.createAndSetCurrentUser("U3", "premium@example.com", premiumPlan);

        List<Video> accessibleVideos = streamingController.getAccessibleVideos();
        List<Video> allVideos = streamingController.getAllVideos();

        assertEquals(6, accessibleVideos.size());
        assertEquals(allVideos.size(), accessibleVideos.size());
    }
}
