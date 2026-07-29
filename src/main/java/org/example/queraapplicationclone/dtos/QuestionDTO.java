package org.example.queraapplicationclone.dtos;


import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class QuestionDTO {
    private String name;
    private String description;
    private long userId;
    private Set<Long> tagIds;

}
