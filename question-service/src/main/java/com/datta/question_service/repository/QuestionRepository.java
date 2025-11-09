package com.datta.question_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.datta.question_service.model.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

    //  Simple derived query
//    List<Question> findByLanguage(String language);
    
    List<Question> findByLanguageIgnoreCase(String language);

	 //  Oracle-safe random query using sequence and param binding
    @Query(value = """
            SELECT id 
            FROM (
                SELECT q.id 
                FROM QUESTION q 
                WHERE q.language = :language 
                ORDER BY DBMS_RANDOM.VALUE
            )
            WHERE ROWNUM <= :numQ
            """, nativeQuery = true)
    List<Integer> getRandomQuestionIds(
            @Param("language") String language, 
            @Param("numQ") int numQ);
}

