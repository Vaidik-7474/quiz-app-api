package com.example.quiz.repository;

import com.example.quiz.model.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionsRepository extends JpaRepository<Questions, Integer> {
    @Query(value = """
    SELECT q.*
    FROM questions q
    WHERE q.id NOT IN (
        SELECT q_id FROM user_questions_record WHERE name = :userName
    )
    ORDER BY RAND()
    LIMIT 1
    """, nativeQuery = true)
    Questions findRandomUnattemptedQuestion(@Param("userName") String userName);
}
