package org.example.queraapplicationclone.repositories;

import org.example.queraapplicationclone.models.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}
