package de.fhac.quizapp.logic.quiz;

import android.view.View;

import java.util.stream.Stream;

public abstract class Question {
    protected String fragestellung;

    protected Question(String fragestellung){
        this.fragestellung = fragestellung;
    }

    public String getFragestellung(){
        return this.fragestellung;
    }

    public abstract Stream<View> getViews();

    public abstract boolean validiereAntwort(View view);
}
