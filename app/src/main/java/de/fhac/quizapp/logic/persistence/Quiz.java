package de.fhac.quizapp.logic.persistence;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.io.Serializable;
import java.util.List;

public class Quiz implements Serializable {
    private String name;
    private List<QuestionDto> questions;

    @JsonCreator
    public Quiz(@JsonProperty("name") String name,
                @JsonProperty("questions") List<QuestionDto> questions)
    {
        this.name = name;
        this.questions = questions;
    }

    @JsonGetter("name")
    public String getName() {
        return this.name;
    }

    @JsonGetter("questions")
    public List<QuestionDto> getQuestions() {
        return this.questions;
    }
}
