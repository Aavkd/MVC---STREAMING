package com.streaming;

import com.streaming.controller.StreamingController;
import com.streaming.controller.UserManagementController;
import com.streaming.repository.UserRepository;
import com.streaming.repository.VideoRepository;
import com.streaming.service.VideoService;
import com.streaming.view.StreamingUI;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize repositories (data layer)
        VideoRepository videoRepo = new VideoRepository();
        UserRepository userRepo = new UserRepository();

        // 2. Initialize services (business logic layer)
        VideoService videoService = new VideoService(videoRepo);

        // 3. Initialize controllers (orchestration layer)
        UserManagementController userController = new UserManagementController(userRepo);
        StreamingController streamingController = new StreamingController(videoService, userController);

        // 4. Initialize UI (presentation layer)
        StreamingUI ui = new StreamingUI(streamingController);

        // 5. Start application
        ui.start();
    }
}
