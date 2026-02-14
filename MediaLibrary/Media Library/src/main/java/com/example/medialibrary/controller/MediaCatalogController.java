
package com.example.medialibrary.controller;

import com.example.medialibrary.model.MediaItem;
import com.example.medialibrary.service.MediaCatalogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
@RequestMapping("/media")
public class MediaCatalogController {
    private final MediaCatalogService mediaCatalogService;

    public MediaCatalogController(MediaCatalogService mediaCatalogService) {
        this.mediaCatalogService = mediaCatalogService;
    }

    @GetMapping
    public String getAllMedia(Model model) {
        List<MediaItem> mediaList = mediaCatalogService.getAllMedia();
        model.addAttribute("mediaList", mediaList);
        return "media";
    }

    @PostMapping("/add")
    public String addMedia(@RequestParam String title) {
        mediaCatalogService.addMedia(title);
        return "redirect:/media";
    }

    @PostMapping("/upload")
    public String uploadMedia(@RequestParam String title, @RequestParam("file") MultipartFile file) {
        mediaCatalogService.uploadMedia(title, file);
        return "redirect:/media";
    }
}
