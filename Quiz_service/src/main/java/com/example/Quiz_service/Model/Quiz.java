package com.example.Quiz_service.Model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String title;

    @ElementCollection
    private List<Integer> questionsIDs;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Integer> getQuestionsIDs() {
        return questionsIDs;
    }

    public void setQuestionsIDs(List<Integer> questionsIDs) {
        this.questionsIDs = questionsIDs;
    }
}
