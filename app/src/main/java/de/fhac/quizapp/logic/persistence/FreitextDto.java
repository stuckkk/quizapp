package de.fhac.quizapp.logic.persistence;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;

public class FreitextDto extends QuestionDto {
    private final String loesung;

    public FreitextDto(String fragestellung, String loesung) {
        this("freitext", fragestellung, loesung);
    }

    @JsonCreator
    public FreitextDto(
            @JsonProperty("type") String type,
            @JsonProperty("question") String fragestellung,
            @JsonProperty("solution") String loesung
    ) {
        super(type, fragestellung);
        this.loesung = loesung;
    }

    @JsonGetter("solution")
    public String getLoesung() {
        return this.loesung;
    }
}
