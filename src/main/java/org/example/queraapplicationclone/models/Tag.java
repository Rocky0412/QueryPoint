package org.example.queraapplicationclone.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Tag extends BaseModel {


    private String tagName;
    @ManyToMany(mappedBy = "followedTags")
    private Set<User> followers = new HashSet<>();
    @ManyToMany(mappedBy = "tags")
    private Set<Question> questions = new HashSet<>();
}
