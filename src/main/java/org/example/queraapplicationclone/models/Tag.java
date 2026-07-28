package org.example.queraapplicationclone.models;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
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



    @ManyToMany(mappedBy = "followedTags")
    private Set<User> followers = new HashSet<>();
}
