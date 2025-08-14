package com.example.rockstarquiz.service;

import com.example.rockstarquiz.model.Question;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    private final List<Question> questions;

    public QuizService(ObjectMapper mapper) {
        this.questions = loadQuestions(mapper);
    }

    private List<Question> loadQuestions(ObjectMapper mapper) {
        try {
            ClassPathResource resource = new ClassPathResource("questions.json");
            try (InputStream is = resource.getInputStream()) {
                return mapper.readValue(is, new TypeReference<List<Question>>() {});
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public Optional<Question> findById(int id) {
        return questions.stream().filter(q -> q.getId() == id).findFirst();
    }
}
