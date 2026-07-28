package org.example.queraapplicationclone.repositories;


import org.example.queraapplicationclone.models.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
}
