package com.streaming.service;

import com.streaming.model.User;
import com.streaming.model.Video;
import com.streaming.repository.VideoRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class VideoService {
    private final VideoRepository videoRepository;
    
    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }
    
    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }
    
    public List<Video> getAccessibleVideos(User user) {
        return videoRepository.findByPlan(user.getSubscription().getType());
    }
}
