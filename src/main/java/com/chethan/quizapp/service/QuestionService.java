package com.chethan.quizapp.service;

import com.chethan.quizapp.duo.QuestionDou;
import com.chethan.quizapp.model.Questions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionDou questionDou;

    public List<Questions> getAllQuestions(){
        return questionDou.findAll();

    }
}
