package org.example.queraapplicationclone.dtos;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommentDTO {

    private String comment;
    private Long answerId;
    private Long userId;
    private Long parentCommentId;
}
