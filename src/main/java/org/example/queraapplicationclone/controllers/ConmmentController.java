package org.example.queraapplicationclone.controllers;

import org.example.queraapplicationclone.dtos.CommentDTO;
import org.example.queraapplicationclone.models.Comment;
import org.example.queraapplicationclone.services.CommentService;
import org.example.queraapplicationclone.services.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/v1/comment")
public class ConmmentController {
    private CommentService commentService ;

    public ConmmentController(CommentService commentService) {
        this.commentService = commentService;
    }


    @GetMapping("/answer/{answerId}")
    public ResponseEntity<List<Comment>> getAllComments(@PathVariable Long answerId,
                                                        @RequestParam  int page, @RequestParam int size) {
        List<Comment> comments = commentService.findAllByAnswerId(answerId,page,size);
        return ResponseEntity.ok(comments);
    }


    @GetMapping("/comment/{commentId}")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long commentId
    , @RequestParam int page, @RequestParam int size) {

      List<Comment> reply = commentService.findAllByParentCommentId(commentId,page,size);
      return ResponseEntity.ok(reply);
    }

    @GetMapping("/{commentId}")
    public ResponseEntity<Comment> getComment(@PathVariable Long commentId) {
        Optional<Comment> comment = commentService.findById(commentId);
        return comment.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.ok().build();

    }

    @PostMapping("/comment/create")
    public ResponseEntity<Comment> createComment(@RequestBody CommentDTO comment) {
        Optional<Comment> newComment = commentService.createComment(comment);
        return newComment.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

}
