
package com.example.medialibrary.service;

import com.example.medialibrary.model.MediaItem;
import com.example.medialibrary.repository.MediaItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class MediaCatalogService {
    private final MediaItemRepository mediaItemRepository;

    public MediaCatalogService(MediaItemRepository mediaItemRepository) {
        this.mediaItemRepository = mediaItemRepository;
    }

    public List<MediaItem> getAllMedia() {
        return mediaItemRepository.findAll();
    }

    public void addMedia(String title) {
        mediaItemRepository.save(new MediaItem(title,null));
    }

    public void uploadMedia(String title, MultipartFile file) {
        try {
            String fileName = file.getOriginalFilename();
            Path uploadPath = Path.of("uploads");
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Files.copy(file.getInputStream(), uploadPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
            mediaItemRepository.save(new MediaItem(title, fileName));
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file", e);
        }
    }
}
