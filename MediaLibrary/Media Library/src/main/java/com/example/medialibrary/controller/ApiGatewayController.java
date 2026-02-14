
package com.example.medialibrary.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.medialibrary.service.MediaCatalogService;
import com.example.medialibrary.service.RecommendationService;
import com.example.medialibrary.model.MediaItem;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiGatewayController {
    
    @Autowired
    private MediaCatalogService mediaCatalogService;
    
    @Autowired
    private RecommendationService recommendationService;

    @GetMapping("/media")
    public List<MediaItem> getMedia() {
        return mediaCatalogService.getAllMedia();
    }

    @GetMapping("/recommend/{title}")
    public List<String> getRecommendations(@PathVariable String title) {
        return recommendationService.recommend(title);
    }

    @GetMapping("/status")
    public Map<String, String> status() {
        return Map.of(
            "media", "/api/media",
            "recommendations", "/api/recommend/{title}",
            "status", "operational"
        );
    }
}
