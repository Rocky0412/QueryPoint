package org.example.queraapplicationclone.controllers;

import org.example.queraapplicationclone.dtos.AnswerDTO;
import org.example.queraapplicationclone.models.Answer;
import org.example.queraapplicationclone.models.Question;
import org.example.queraapplicationclone.repositories.AnswerRepository;
import org.example.queraapplicationclone.services.AnswerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/answer")
public class AnswerController {

    private final AnswerService answerService;

    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;

    }

    @GetMapping("/question/{questionId}")
    public ResponseEntity<List<Answer>> getAnswers(@PathVariable Long questionId
    ,int page, int size) {
        return ResponseEntity.status(HttpStatus.OK).body(answerService.findById(questionId, page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Answer> getAnswer(@PathVariable Long id){
        Optional<Answer> answer = answerService.findById(id);
        return answer.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/id")
    public ResponseEntity<?> deleteAnswer(@PathVariable Long id){

        answerService.deleteById(id);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Delete answer ");
    }


    @PostMapping("/create")
    public ResponseEntity<Answer> createAnswer(@RequestBody AnswerDTO answer) {
        Optional<Answer> newAnswer = answerService.createAnswer(answer);
        return newAnswer.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }




}
