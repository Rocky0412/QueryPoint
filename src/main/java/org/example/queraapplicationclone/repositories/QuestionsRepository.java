package org.example.queraapplicationclone.repositories;

import org.example.queraapplicationclone.models.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionsRepository extends JpaRepository<Question, Long> {
}
