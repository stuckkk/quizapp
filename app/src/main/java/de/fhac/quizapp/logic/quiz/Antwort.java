package de.fhac.quizapp.logic.quiz;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Antwort {
    private final String text;
    private final boolean istKorrekt;

    @JsonCreator
    public Antwort(
            @JsonProperty("text") String text,
            @JsonProperty("isCorrect") boolean istKorrekt)
    {
        this.text = text;
        this.istKorrekt = istKorrekt;
    }

    @JsonGetter("text")
    public String getText() {
        return text;
    }

    @JsonGetter("isCorrect")
    public boolean istKorrekt() {
        return istKorrekt;
    }
}
