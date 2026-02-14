package com.example.medialibrary.service;

import com.example.medialibrary.model.MediaItem;
import com.example.medialibrary.repository.MediaItemRepository;
import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.service.OpenAiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    private final MediaItemRepository mediaRepo;
    private final OpenAiService openAiService;

    public RecommendationService(
            MediaItemRepository mediaRepo,
            @Value("${openai.api.key}") String openAiKey) {
        this.mediaRepo = mediaRepo;
        try {
            this.openAiService = new OpenAiService(openAiKey);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize OpenAI service. Please check your API key.");
        }
    }

    public List<String> recommend(String title) {
        List<MediaItem> allMedia = mediaRepo.findAll();
        String searchTerm = title.toLowerCase();
        return allMedia.stream()
            .filter(item -> item.getTitle().toLowerCase().contains(searchTerm))
            .filter(item -> !item.getTitle().equals(title))
            .map(item -> "Title: " + item.getTitle() + ", Image: /uploads/" + item.getImageName())
            .collect(Collectors.toList());
    }
    public String getRecommendation(String title) {
        return "Recommended based on: " + title;
    }

}