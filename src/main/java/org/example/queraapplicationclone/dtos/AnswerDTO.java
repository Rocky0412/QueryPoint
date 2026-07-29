package org.example.queraapplicationclone.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class AnswerDTO {
    private long userId;
    private long questionId;
    private String content;

}
