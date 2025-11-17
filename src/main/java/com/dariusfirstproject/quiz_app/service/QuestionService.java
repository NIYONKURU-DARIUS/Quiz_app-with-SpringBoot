package com.dariusfirstproject.quiz_app.service;
import com.dariusfirstproject.quiz_app.dao.QuestionDao;
import com.dariusfirstproject.quiz_app.entity.Questions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
@Service
public class QuestionService {
   @Autowired
   QuestionDao questionDao;
 public ResponseEntity<List<Questions>> getAllQuestions(){
     try{
         return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
     }catch(Exception e){
         e.printStackTrace();
     }
     return new ResponseEntity<>(HttpStatus.NOT_FOUND);
 }
 public ResponseEntity<List<Questions>> getQuestionsByCategory(String category){
     try{
         return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.OK);
     }catch(Exception e){
         e.printStackTrace();
     }
     return new ResponseEntity<>(HttpStatus.NOT_FOUND);

 }
 public ResponseEntity<String> addQuestion(@RequestBody Questions question){
     try{
         questionDao.save(question);
         String message = "You've successfully added the question in Database!!";
         return new ResponseEntity<>(message, HttpStatus.CREATED);
     }catch(Exception e){
         e.printStackTrace();
     }
       return new ResponseEntity<>(HttpStatus.SERVICE_UNAVAILABLE);
 }
 public ResponseEntity<String>  deleteQuestion(@PathVariable Integer Id){
     try{
         questionDao.deleteById(Id);
         String message = "You've successfully deleted the question in Database!!";
         return  new ResponseEntity<>(message, HttpStatus.ACCEPTED);
     }catch(Exception e){
         e.printStackTrace();
     }
     return new ResponseEntity<>(HttpStatus.NOT_FOUND);
 }
public ResponseEntity<String> updateQuestion(@RequestBody Questions question){
     try{
         questionDao.save(question);
         String message = "You've successfully updated the question in Database!!";
         return new  ResponseEntity<>(message, HttpStatus.CREATED);
     } catch(Exception e){
         e.printStackTrace();
     }
   return new  ResponseEntity<>(HttpStatus.SERVICE_UNAVAILABLE);
 }
}
