package com.dariusfirstproject.quiz_app.dao;

import com.dariusfirstproject.quiz_app.entity.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Questions,Integer> {
    List<Questions> findByCategory(String category);
    @Query(value = """
    (SELECT * FROM questions 
     WHERE category = :category AND difficultylevel = 'Easy'
     ORDER BY RANDOM() 
     LIMIT :easy)
    UNION ALL
    (SELECT * FROM questions 
     WHERE category = :category AND difficultylevel = 'Medium'
     ORDER BY RANDOM() 
     LIMIT :medium)
    UNION ALL
    (SELECT * FROM questions 
     WHERE category = :category AND difficultylevel = 'Hard'
     ORDER BY RANDOM() 
     LIMIT :hard)
""", nativeQuery = true)
    List<Questions> findRandomQuestionsByCategory(
            @Param("category") String category,
            @Param("easy") int easy,
            @Param("medium") int medium,
            @Param("hard") int hard
    );

}
