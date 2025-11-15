package com.netflix.metadata_service.service;

import com.netflix.metadata_service.dto.StatusUpdateDto;
import com.netflix.metadata_service.dto.VideoDto;
import com.netflix.metadata_service.entity.Video;
import com.netflix.metadata_service.repository.VideoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class VideoService {
    private final VideoRepository repo;
    public VideoService(VideoRepository videoRepository) {
        this.repo = videoRepository;
    }

    public Video create(VideoDto dto) {
        Video v = new Video();
        v.setTitle(dto.getTitle());
        v.setDescription(dto.getDescription());
        v.setStatus("UPLOADED");
        v.setManifestPath(dto.getManifestPath());
        v.setCreatedAt(Instant.now());
        v.setUpdatedAt(Instant.now());
        return repo.save(v);
    }

    public List<Video> listAll() {
        return repo.findAll();
    }

    public Video get(UUID id) {
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public Video updateStatus(UUID id, StatusUpdateDto dto) {
        Video v = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Video not found"));
        if (dto.getStatus() != null) v.setStatus(dto.getStatus());
        if (dto.getManifestPath() != null) v.setManifestPath(dto.getManifestPath());
        v.setUpdatedAt(Instant.now());
        return repo.save(v);
    }
}
