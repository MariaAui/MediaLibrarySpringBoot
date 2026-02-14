package com.example.medialibrary.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;


@Entity
public class MediaItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String imageName; // stores the filename

    public MediaItem() {}
    public MediaItem(String title) {
        this.title = title;
        this.imageName = null;
    }


    public MediaItem(String title, String imageName) {
        this.title = title;
        this.imageName = imageName;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getImageName() { return imageName; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setImageName(String imageName) { this.imageName = imageName; }
}

