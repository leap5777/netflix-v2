package com.netflix.metadata_service.controller;

import com.netflix.metadata_service.dto.StatusUpdateDto;
import com.netflix.metadata_service.dto.VideoDto;
import com.netflix.metadata_service.entity.Video;
import com.netflix.metadata_service.service.VideoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/videos")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @PostMapping
    public ResponseEntity<Video> create(@Valid @RequestBody VideoDto dto) {
        Video created = videoService.create(dto);
        return ResponseEntity.created(URI.create("/api/v1/videos/" + created.getId())).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Video>> list() {
        return ResponseEntity.ok(videoService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Video> get(@PathVariable("id") UUID id) {
        Video v = videoService.get(id);
        if (v == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(v);
    }

    @PostMapping("/{id}/status")
    public ResponseEntity<Video> updateStatus(@PathVariable("id") UUID id, @RequestBody StatusUpdateDto dto) {
        Video updated = videoService.updateStatus(id, dto);
        return ResponseEntity.ok(updated);
    }
}
