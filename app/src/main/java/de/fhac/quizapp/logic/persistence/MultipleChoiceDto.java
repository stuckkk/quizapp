package de.fhac.quizapp.logic.persistence;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class MultipleChoiceDto extends QuestionDto{
    private final List<AntwortDto> antworten;

    public MultipleChoiceDto(String fragestellung, List<AntwortDto> antworten) {
        this("multiple-choice", fragestellung, antworten);
    }

    @JsonCreator
    public MultipleChoiceDto(
            @JsonProperty("type") String type,
            @JsonProperty("question") String fragestellung,
            @JsonProperty("answers") List<AntwortDto> antworten)
    {
        super(type, fragestellung);
        this.antworten = antworten;
    }

    @JsonGetter("answers")
    public List<AntwortDto> getAntworten() {
        return this.antworten;
    }
}
