package org.example.queraapplicationclone.services;


import org.example.queraapplicationclone.dtos.AnswerDTO;
import org.example.queraapplicationclone.models.Answer;
import org.example.queraapplicationclone.repositories.AnswerRepository;
import org.example.queraapplicationclone.repositories.QuestionsRepository;
import org.example.queraapplicationclone.repositories.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AnswerService {

    private final AnswerRepository answerRepository;
    private final UserRepository userRepository;
    private final QuestionsRepository questionsRepository;

    public AnswerService(AnswerRepository answerRepository, UserRepository userRepository, QuestionsRepository questionsRepository) {
        this.answerRepository = answerRepository;
        this.userRepository = userRepository;
        this.questionsRepository = questionsRepository;
    }

   List<Answer> findById(Long questionId, int page, int size) {
        return answerRepository.findByQuestionId(questionId, PageRequest.of(page,size)).getContent();
   }

   Optional<Answer> findById(Long answerId) {
        return answerRepository.findById(answerId);
   }

   void deleteById(Long answerId) {
        answerRepository.deleteById(answerId);
   }
   Optional<Answer> create(AnswerDTO answer) {
      Answer newAnswer = new Answer();
      newAnswer.setAnswerText(answer.getContent());
      newAnswer.setQuestion(questionsRepository.findById(answer.getQuestionId()).get());
      newAnswer.setUser(userRepository.findById(answer.getUserId()).get());
      answerRepository.save(newAnswer);
      return Optional.of(newAnswer);
   }
}
