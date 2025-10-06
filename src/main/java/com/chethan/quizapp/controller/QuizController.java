package com.chethan.quizapp.controller;

import com.chethan.quizapp.model.Questions;
import com.chethan.quizapp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;
import java.util.List;

@RestController
@RequestMapping("questions")
public class QuizController {

    @Autowired
    QuestionService questionService;
    @GetMapping("getAllQuestions")

    public List<Questions> getAllQuestions(){
        return questionService.getAllQuestions();
    }
}
