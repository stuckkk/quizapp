package de.fhac.quizapp.logic.persistence;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;

public abstract class QuestionDto {
    private final String type;
    private final String fragestellung;

    @JsonCreator
    public QuestionDto(
            @JsonProperty("type") String type,
            @JsonProperty("question") String fragestellung)
    {
        this.type = type;
        this.fragestellung = fragestellung;
    }

    @JsonGetter("type")
    public String getType() {
        return this.type;
    }

    @JsonGetter("question")
    public String getFragestellung() {
        return this.fragestellung;
    }

}
