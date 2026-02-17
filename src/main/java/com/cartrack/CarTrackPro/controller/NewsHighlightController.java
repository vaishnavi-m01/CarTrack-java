package com.cartrack.CarTrackPro.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.cartrack.CarTrackPro.model.NewsHighlightModel;

import com.cartrack.CarTrackPro.entity.NewsHighlightEntity;
import com.cartrack.CarTrackPro.service.NewsHighlightService;

@RestController
@RequestMapping("/news-highlights")
public class NewsHighlightController {

    @Autowired
    private NewsHighlightService newsHighlightService;

    @PostMapping
    public ResponseEntity<NewsHighlightEntity> createNewsHighlight(
            @RequestBody NewsHighlightModel newsHighlight) {
        return ResponseEntity.ok(newsHighlightService.save(newsHighlight));
    }

    @PostMapping(value = "/{id}/upload", consumes = org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<NewsHighlightEntity> uploadFile(
            @PathVariable("id") Integer id,
            @RequestParam("file") org.springframework.web.multipart.MultipartFile file) {
        return ResponseEntity.ok(newsHighlightService.uploadFile(id, file));
    }

    @GetMapping
    public ResponseEntity<List<NewsHighlightEntity>> getAllNewsHighlights() {
        return ResponseEntity.ok(newsHighlightService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NewsHighlightEntity> getNewsHighlightById(@PathVariable("id") Integer id) {
        Optional<NewsHighlightEntity> newsHighlight = newsHighlightService.getById(id);
        return newsHighlight.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/trending")
    public ResponseEntity<List<NewsHighlightEntity>> getTrendingNews() {
        return ResponseEntity.ok(newsHighlightService.getTrending());
    }

    @GetMapping("/type/{typeId}")
    public ResponseEntity<List<NewsHighlightEntity>> getNewsByTypeId(@PathVariable("typeId") Integer typeId) {
        return ResponseEntity.ok(newsHighlightService.getByTypeId(typeId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NewsHighlightEntity> updateNewsHighlight(
            @PathVariable("id") Integer id,
            @RequestBody NewsHighlightModel newsHighlight) {
        NewsHighlightEntity updatedHighlight = newsHighlightService.update(id, newsHighlight);
        if (updatedHighlight != null) {
            return ResponseEntity.ok(updatedHighlight);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNewsHighlight(@PathVariable("id") Integer id) {
        newsHighlightService.delete(id);
        return ResponseEntity.ok().build();
    }
}
