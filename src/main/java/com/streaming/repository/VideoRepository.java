package com.streaming.repository;

import com.streaming.model.PlanType;
import com.streaming.model.Video;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

@Repository
public class VideoRepository {
    private final List<Video> videos;
    
    public VideoRepository() {
        videos = new ArrayList<>();
        videos.add(new Video("V1", "Breaking Bad", "480p", PlanType.FREE));
        videos.add(new Video("V2", "The Crown", "720p", PlanType.BASIC));
        videos.add(new Video("V3", "Stranger Things", "1080p", PlanType.BASIC));
        videos.add(new Video("V4", "The Midnight Club", "4K", PlanType.PREMIUM));
        videos.add(new Video("V5", "Narcos", "480p", PlanType.FREE));
        videos.add(new Video("V6", "Avatar 2", "4K", PlanType.PREMIUM));
    }
    
    public List<Video> findAll() {
        return new ArrayList<>(videos);
    }
    
    public List<Video> findByPlan(PlanType plan) {
        return videos.stream()
                .filter(video -> isAccessible(video.getRequiredPlan(), plan))
                .collect(Collectors.toList());
    }
    
    private boolean isAccessible(PlanType requiredPlan, PlanType userPlan) {
        return switch (userPlan) {
            case FREE -> requiredPlan == PlanType.FREE;
            case BASIC -> requiredPlan == PlanType.FREE || requiredPlan == PlanType.BASIC;
            case PREMIUM -> true;
        };
    }
}
