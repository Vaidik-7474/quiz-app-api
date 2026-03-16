package com.example.quiz.repository;

import com.example.quiz.model.UserQuestionsRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserQuestionsRepository extends JpaRepository<UserQuestionsRecord, Integer> {
    @Modifying
    @Query(value = """
    UPDATE user_questions_record
    SET is_attempted = true
    WHERE name = :userName
    AND q_id = :qId
    AND is_attempted = false
    """, nativeQuery = true)
    int markAttempted(@Param("userName") String userName,
                      @Param("qId") int qId);




    //@Query(value = "select name from user_questions_record where name = ?1 and q_id = ?2", nativeQuery = true)
    //String checkQuestionAlreadyExistingForUser(String name, int id);

    //@Query(value = "select is_attempted from user_questions_record where name = ?1 and q_id = ?2", nativeQuery = true)
    //boolean checkAlreadyAttempted(String name, int id);

    //@Modifying
    //@Transactional
    //@Query(value = "update user_questions_record set is_attempted = true where name = ?1 and q_id = ?2", nativeQuery = true)
    //void updateAttemptedStatus(String name, int id);
}
