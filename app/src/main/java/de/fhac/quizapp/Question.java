package de.fhac.quizapp;

import android.content.Context;
import android.widget.Button;

import java.util.stream.Stream;

public abstract class Question {
    protected String fragestellung;
    protected Antwort[] antworten;

    protected Question(String fragestellung){
        this.fragestellung = fragestellung;
    }
    protected abstract Stream<Button> getButtons(Context context);

    public String getFragestellung(){
        return this.fragestellung;
    }
}
