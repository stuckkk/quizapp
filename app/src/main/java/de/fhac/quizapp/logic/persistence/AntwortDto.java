package de.fhac.quizapp.logic.persistence;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AntwortDto {
    private final String text;
    private final boolean istKorrekt;

    @JsonCreator
    public AntwortDto(
            @JsonProperty("text") String text,
            @JsonProperty("isCorrect") boolean istKorrekt) {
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