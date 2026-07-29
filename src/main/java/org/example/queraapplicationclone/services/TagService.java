package org.example.queraapplicationclone.services;

import lombok.Getter;
import org.example.queraapplicationclone.dtos.TagDTO;
import org.example.queraapplicationclone.models.Tag;
import org.example.queraapplicationclone.repositories.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }


    public List<Tag> getTags() {
        return tagRepository.findAll();
    }


     public Tag getTag(long id) {
        return tagRepository.findById(id).orElse(null);
     }

    public Tag createTag(TagDTO tagDTO) {
        Tag newTag = Tag
                .builder()
                .tagName(tagDTO.getTagName())
                .build();
        tagRepository.save(newTag);
        return newTag;
     }

    public void deleteTag(long id) {
        tagRepository.deleteById(id);
     }



}
