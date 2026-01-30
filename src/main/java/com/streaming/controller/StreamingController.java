package com.streaming.controller;

import com.streaming.exception.UserAlreadyExistsException;
import com.streaming.model.Subscription;
import com.streaming.model.User;
import com.streaming.model.Video;
import com.streaming.service.VideoService;

import java.util.List;

public class StreamingController {
    private final VideoService videoService;
    private final UserManagementController userManagementController;
    private User currentUser;
    
    public StreamingController(VideoService videoService, UserManagementController userManagementController) {
        this.videoService = videoService;
        this.userManagementController = userManagementController;
    }
    
    public User createAndSetCurrentUser(String id, String email, Subscription subscription) throws UserAlreadyExistsException {
        this.currentUser = userManagementController.createUser(id, email, subscription);
        return this.currentUser;
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
    
    public List<Video> getAllVideos() {
        return videoService.getAllVideos();
    }
    
    public List<Video> getAccessibleVideos() {
        return videoService.getAccessibleVideos(currentUser);
    }
}
