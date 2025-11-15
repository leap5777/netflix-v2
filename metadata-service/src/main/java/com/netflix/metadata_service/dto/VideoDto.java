package com.netflix.metadata_service.dto;

import jakarta.validation.constraints.NotBlank;

public class VideoDto {
    @NotBlank
    private String title;
    private String description;
    private String manifestPath;

    // getters/setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getManifestPath() { return manifestPath; }
    public void setManifestPath(String manifestPath) { this.manifestPath = manifestPath; }
}
