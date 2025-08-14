package com.example.rockstarquiz.controller;

import com.example.rockstarquiz.dto.AnswerRequest;
import com.example.rockstarquiz.dto.AnswerResponse;
import com.example.rockstarquiz.model.Question;
import com.example.rockstarquiz.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping
    public List<Question> getAll() {
        // For security, do not expose the correct answers to the client.
        return quizService.getQuestions().stream().map(q -> {
            Question safe = new Question();
            safe.setId(q.getId());
            safe.setText(q.getText());
            safe.setOptions(q.getOptions());
            // no answer field
            return safe;
        }).toList();
    }

    @PostMapping("/answer")
    public ResponseEntity<AnswerResponse> checkAnswer(@RequestBody AnswerRequest request) {
        return quizService.findById(request.getQuestionId())
                .map(q -> {
                    boolean correct = q.getAnswer().equalsIgnoreCase(request.getSelected());
                    return ResponseEntity.ok(new AnswerResponse(correct, q.getAnswer()));
                })
                .orElse(ResponseEntity.badRequest().build());
    }
}
