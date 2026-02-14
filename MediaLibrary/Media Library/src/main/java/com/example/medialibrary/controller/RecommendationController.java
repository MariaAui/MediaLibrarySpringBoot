
package com.example.medialibrary.controller;

import com.example.medialibrary.service.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MissingServletRequestParameterException;

import java.util.List;

@RestController
@RequestMapping("/recommend")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping
    public ResponseEntity<?> getRecommendations(@RequestParam(required = true) String title) {
        try {
            List<String> recommendations = recommendationService.recommend(title);
            return ResponseEntity.ok(recommendations);
        } catch (Exception e) {
            if (e instanceof MissingServletRequestParameterException) {
                return ResponseEntity.badRequest().body("Please provide a title parameter to get recommendations");
            }
            return ResponseEntity.badRequest().body("Error getting recommendations: " + e.getMessage());
        }
    }
}
