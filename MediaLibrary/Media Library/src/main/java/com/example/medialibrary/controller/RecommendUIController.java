
package com.example.medialibrary.controller;

import com.example.medialibrary.service.RecommendationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/recommend-ui")
public class RecommendUIController {
    
    private final RecommendationService recommendationService;

    public RecommendUIController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping
    public String showRecommendations(@RequestParam(required = false) String title, Model model) {
        if (title != null && !title.trim().isEmpty()) {
            model.addAttribute("recommendations", recommendationService.recommend(title));
            model.addAttribute("title", title);
        }
        return "recommend";
    }
}
