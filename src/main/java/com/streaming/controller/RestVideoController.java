package com.streaming.controller;

import com.streaming.exception.UserNotFoundException;
import com.streaming.model.User;
import com.streaming.model.Video;
import com.streaming.service.VideoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class RestVideoController {

    private final VideoService videoService;
    private final UserManagementController userController;

    public RestVideoController(VideoService videoService, UserManagementController userController) {
        this.videoService = videoService;
        this.userController = userController;
    }

    @GetMapping
    public List<Video> getAllVideos() {
        return videoService.getAllVideos();
    }

    @GetMapping("/accessible")
    public ResponseEntity<?> getAccessibleVideos(@RequestParam String userId) {
        try {
            User user = userController.getUser(userId);
            List<Video> videos = videoService.getAccessibleVideos(user);
            return new ResponseEntity<>(videos, HttpStatus.OK);
        } catch (UserNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}
