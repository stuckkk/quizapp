package de.fhac.quizapp;

import android.content.Context;
import android.widget.Button;

import java.util.List;

public abstract class Question {
    protected String fragestellung;

    protected Question(String fragestellung){
        this.fragestellung = fragestellung;
    }
    protected abstract List<Button> getButtons(Context context);

    public String getFragestellung(){
        return this.fragestellung;
    }
}
