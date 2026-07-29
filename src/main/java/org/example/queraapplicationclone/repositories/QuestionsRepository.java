package org.example.queraapplicationclone.repositories;

import org.example.queraapplicationclone.models.Question;
import org.example.queraapplicationclone.models.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface QuestionsRepository extends JpaRepository<Question, Long> {

    Page<Question> findByTagsId(Long tagId, Pageable pageable);

    @Query("""
    SELECT DISTINCT q
    FROM Question q
    JOIN q.tags t
    WHERE t.id IN :tagIds
    """)
    Page<Question> findQuestionByTagsId(
            @Param("tagIds") Set<Long> tagIds,
            Pageable pageable
    );


}
