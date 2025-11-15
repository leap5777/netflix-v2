package com.netflix.metadata_service.dto;

public class StatusUpdateDto {
    private String status;
    private String manifestPath;

    // getters/setters
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getManifestPath() { return manifestPath; }
    public void setManifestPath(String manifestPath) { this.manifestPath = manifestPath; }
}
