package de.fhac.quizapp.logic.persistence;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSetter;

import java.util.ArrayList;
import java.util.List;

import de.fhac.quizapp.logic.quiz.Question;

public class Quiz {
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
