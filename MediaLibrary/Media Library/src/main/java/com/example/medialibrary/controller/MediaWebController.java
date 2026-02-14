
package com.example.medialibrary.controller;

import com.example.medialibrary.model.MediaItem;
import com.example.medialibrary.repository.MediaItemRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Controller
@RequestMapping("/media-ui")
public class MediaWebController {

    private final MediaItemRepository mediaRepo;

    public MediaWebController(MediaItemRepository mediaRepo) {
        this.mediaRepo = mediaRepo;
    }

    @GetMapping
    public String viewMedia(Model model) {
        model.addAttribute("mediaList", mediaRepo.findAll());
        return "media";
    }

    @PostMapping("/add")
    public String addMedia(@RequestParam String title) {
        mediaRepo.save(new MediaItem(title, title));
        return "redirect:/media-ui";
    }

    @PostMapping("/upload")
    public String handleImageUpload(@RequestParam("title") String title,
                                  @RequestParam("file") MultipartFile file) {
        try {
            String uploadDir = "uploads/";
            File uploadPath = new File(uploadDir);
            if (!uploadPath.exists()) {
                uploadPath.mkdirs();
            }

            String filename = file.getOriginalFilename();
            Path filePath = Paths.get(uploadDir, filename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            
            mediaRepo.save(new MediaItem(title, filename));
            return "redirect:/media-ui";
        } catch (IOException e) {
            e.printStackTrace();
            return "redirect:/media-ui?error=true";
        }
    }
}
