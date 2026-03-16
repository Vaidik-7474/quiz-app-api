package com.example.quiz.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user_questions_record")
public class UserQuestionsRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Column(name = "q_id")
    private int qId;

    @Column(name = "is_attempted")
    private boolean isAttempted;


    @PrePersist
    public void prePersist() {
        this.isAttempted = false;
    }

    public UserQuestionsRecord(String name, int qId, boolean isAttempted) {
        this.name = name;
        this.qId = qId;
        this.isAttempted = isAttempted;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getqId() {
        return qId;
    }

    public void setqId(int qId) {
        this.qId = qId;
    }

    public boolean isAttempted() {
        return isAttempted;
    }

    public void setAttempted(boolean attempted) {
        isAttempted = attempted;
    }
}
