package com.dariusfirstproject.quiz_app.service;

import com.dariusfirstproject.quiz_app.dao.QuestionDao;
import com.dariusfirstproject.quiz_app.dao.QuizDao;
import com.dariusfirstproject.quiz_app.entity.QuestionWrapper;
import com.dariusfirstproject.quiz_app.entity.Questions;
import com.dariusfirstproject.quiz_app.entity.Quiz;
import com.dariusfirstproject.quiz_app.entity.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<String> createQuiz(@RequestParam String category, @RequestParam int easy, @RequestParam int medium, @RequestParam int hard, @RequestParam String title) {
        try {
             List<Questions> questions = questionDao.findRandomQuestionsByCategory(category,easy,medium,hard);
             Quiz quiz = new Quiz();
             quiz.setTitle(title);
             quiz.setQuestions(questions);
             quizDao.save(quiz);
             return new ResponseEntity<>("You have successfully created a quiz", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.SERVICE_UNAVAILABLE);
        }
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id) {
        try{
            Optional<Quiz> quiz = quizDao.findById(id);
            List<Questions> questionsFromDB = quiz.get().getQuestions();
            List<QuestionWrapper> questionForUser = new ArrayList<>();
            for(Questions question : questionsFromDB){
                QuestionWrapper qw = new QuestionWrapper(question.getId(),question.getQuestion(),question.getOption1(),question.getOption2(),question.getOption3(),question.getOption4());
                questionForUser.add(qw);
            }
            return new ResponseEntity<>(questionForUser, HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;

    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        try{
            Quiz quiz = quizDao.findById(id).get();
            List<Questions> questions = quiz.getQuestions();
            int i = 0;
            int right=0;
            for(Response response : responses){
                if(response.getResponse().equals(questions.get(i).getRightanswer()))
                      right++;
                i++;
            }
            return new ResponseEntity<>(right, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}
