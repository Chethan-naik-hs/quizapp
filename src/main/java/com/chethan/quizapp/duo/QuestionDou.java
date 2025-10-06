package com.chethan.quizapp.duo;

import com.chethan.quizapp.model.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionDou extends JpaRepository<Questions, Integer> {

}
