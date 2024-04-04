package de.fhac.quizapp.logic.persistence;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;

import de.fhac.quizapp.logic.quiz.Schaetzfrage;

public class SchaetzfrageDto extends QuestionDto {
    private double loesung;
    private double toleranz;

    public SchaetzfrageDto(String fragestellung, double loesung, double toleranz) {
        this("schaetzfrage", fragestellung, loesung, toleranz);
    }

    @JsonCreator
    public SchaetzfrageDto (
            @JsonProperty("type") String type,
            @JsonProperty("question") String fragestellung,
            @JsonProperty("answer") double loesung,
            @JsonProperty("tolerance") double toleranz
    ) {
        super(type, fragestellung);

        this.loesung = loesung;
        this.toleranz = toleranz;
    }

    @JsonGetter("answer")
    public double getLoesung() {
        return this.loesung;
    }

    @JsonGetter("tolerance")
    public double getToleranz() {
        return this.toleranz;
    }
}
