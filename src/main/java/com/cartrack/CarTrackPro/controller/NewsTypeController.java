package com.cartrack.CarTrackPro.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cartrack.CarTrackPro.entity.NewsTypeEntity;
import com.cartrack.CarTrackPro.service.NewsTypeService;

@RestController
@RequestMapping("/news-types")
public class NewsTypeController {

    @Autowired
    private NewsTypeService newsTypeService;

    @PostMapping
    public ResponseEntity<NewsTypeEntity> createNewsType(@RequestBody NewsTypeEntity newsType) {
        NewsTypeEntity savedType = newsTypeService.save(newsType);
        return ResponseEntity.ok(savedType);
    }

    @GetMapping
    public ResponseEntity<List<NewsTypeEntity>> getAllNewsTypes() {
        return ResponseEntity.ok(newsTypeService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<NewsTypeEntity> getNewsTypeById(@PathVariable("id") Integer id) {
        Optional<NewsTypeEntity> newsType = newsTypeService.getById(id);
        return newsType.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<NewsTypeEntity> updateNewsType(@PathVariable("id") Integer id,
            @RequestBody NewsTypeEntity newsType) {
        NewsTypeEntity updatedType = newsTypeService.update(id, newsType);
        if (updatedType != null) {
            return ResponseEntity.ok(updatedType);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNewsType(@PathVariable("id") Integer id) {
        newsTypeService.delete(id);
        return ResponseEntity.ok().build();
    }
}
