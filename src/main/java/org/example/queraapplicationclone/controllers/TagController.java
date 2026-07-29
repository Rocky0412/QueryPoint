package org.example.queraapplicationclone.controllers;

import org.example.queraapplicationclone.dtos.TagDTO;
import org.example.queraapplicationclone.models.Tag;
import org.example.queraapplicationclone.repositories.TagRepository;
import org.example.queraapplicationclone.services.TagService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/tag")
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public ResponseEntity<List<Tag>> getAllTags() {
        return ResponseEntity.ok().body(tagService.getTags());
    }

    @GetMapping("/{tagId}")
    public ResponseEntity<Optional<Tag>> getTagById(@PathVariable long tagId) {
        return ResponseEntity.ok().body(Optional.ofNullable(tagService.getTag(tagId)));
    }

    @PostMapping("/create")
    public ResponseEntity<Tag> createTag(@RequestBody TagDTO tagDTO) {
        /**
         * create TAG
         */
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(tagService.createTag(tagDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTag(@PathVariable long id) {
        tagService.deleteTag(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("User deleted successfully");
    }
}
