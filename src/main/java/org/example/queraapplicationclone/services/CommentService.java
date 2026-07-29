package org.example.queraapplicationclone.services;


import org.example.queraapplicationclone.dtos.CommentDTO;
import org.example.queraapplicationclone.models.Answer;
import org.example.queraapplicationclone.models.Comment;
import org.example.queraapplicationclone.models.User;
import org.example.queraapplicationclone.repositories.AnswerRepository;
import org.example.queraapplicationclone.repositories.CommentRepository;
import org.example.queraapplicationclone.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    /*
     *
     *     private String comment;
     *     private long answerId;
     *     private long userId;
     *     private long parentCommentId;
     */
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private  final AnswerRepository answerRepository;

    public CommentService(CommentRepository commentRepository, UserRepository userRepository, AnswerRepository answerRepository) {
        this.commentRepository = commentRepository;
        this.userRepository = userRepository;
        this.answerRepository = answerRepository;
    }
   public List<Comment> findAllByParentCommentId(Long parentCommentId,int page,int size) {
        return commentRepository.findByParentCommentId(parentCommentId,
                PageRequest.of(page,size)).getContent();
    }

    public List<Comment> findAllByAnswerId(Long answerId,int page,int size) {
        return commentRepository.findByAnswerId(answerId,PageRequest.of(page,size)).getContent();
    }

    public Optional<Comment> findById(Long commentId) {
        return commentRepository.findById(commentId);
    }

    public Optional<Comment> createComment(CommentDTO comment) {
        Comment newComment = new Comment();
        newComment.setCommentText(comment.getComment());
        Optional<Answer> answer = answerRepository.findById(comment.getAnswerId());
        answer.ifPresent(newComment::setAnswer);
        if(comment.getParentCommentId() != null){

            Optional<Comment> parentComment = commentRepository.findById(comment.getParentCommentId());
            parentComment.ifPresent(newComment::setParentComment);

        }
        Optional<User> user = userRepository.findById(comment.getUserId());
        user.ifPresent(newComment::setUser);
        commentRepository.save(newComment);
        return Optional.of(newComment);
    }

    public  void deleteComment(Long commentId) {
        commentRepository.deleteById(commentId);
    }
}
