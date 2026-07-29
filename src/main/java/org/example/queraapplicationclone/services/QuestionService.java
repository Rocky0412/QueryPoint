package org.example.queraapplicationclone.services;


import org.example.queraapplicationclone.dtos.QuestionDTO;
import org.example.queraapplicationclone.models.Question;
import org.example.queraapplicationclone.models.Tag;
import org.example.queraapplicationclone.repositories.QuestionsRepository;
import org.example.queraapplicationclone.repositories.TagRepository;
import org.example.queraapplicationclone.repositories.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class QuestionService {
    private final QuestionsRepository questionsRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;

    public QuestionService(QuestionsRepository questionsRepository, UserRepository userRepository, TagRepository tagRepository) {
        this.questionsRepository = questionsRepository;
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
    }
   public Optional<Question> findById(long id) {
        return questionsRepository.findById(id);
    }

    public List<Question> findAll() {
        return questionsRepository.findAll();
    }
    public void deleteById(long id) {
        questionsRepository.deleteById(id);
    }
    // Pagination applied here
    public List<Question>  getQuestions(int  offset, int limit) {
        return questionsRepository.findAll(PageRequest.of(offset,limit)).getContent();
    }
    public Question createQuestion( QuestionDTO question) {

        Question newQuestion = Question
                .builder()
                .user(userRepository.findById(question.getUserId()).get())
                .question_description(question.getDescription())
                .question_name(question.getName())
                .build();
              Set<Tag> tags = question.getTagIds().stream()
                .map(tagRepository::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toSet());
              newQuestion.setTags(tags);
        return newQuestion;
    }
}
