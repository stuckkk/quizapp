package de.fhac.quizapp;

import android.content.Context;
import android.widget.Button;

import java.util.HashMap;
import java.util.stream.Stream;

public class MultipleChoiceQuestion extends Question{
    private final HashMap<Button, Antwort> mapping;
    private final Button [] buttons;
    protected MultipleChoiceQuestion(String fragestellung, Antwort[] antworten, Context context) {
        super(fragestellung);
        this.buttons = new Button[antworten.length];
        this.antworten = antworten;
        mapping = new HashMap<>();
        for(int i = 0; i < antworten.length; i++){
            buttons[i] = new Button(context);
            buttons[i].setText(antworten[i].getText());
            this.mapping.put(buttons[i], antworten[i]);
        }
    }

    @Override
    protected Stream<Button> getButtons(Context context) {
        return Stream.of(buttons);
    }

    public Antwort getAntwortVonButton(Button b){
        return this.mapping.get(b);
    }
}
