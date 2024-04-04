package de.fhac.quizapp.logic.quiz;

import android.view.View;

import java.util.List;

public abstract class Question {
    protected String fragestellung;

    protected Question(String fragestellung) throws IllegalArgumentException{
        if(fragestellung == null || fragestellung.isEmpty()){
            throw new IllegalArgumentException("Fragestellung ist leer.");
        }
        this.fragestellung = fragestellung;
    }

    public String getFragestellung(){
        return this.fragestellung;
    }

    public abstract List<View> getViews();

    public abstract boolean validiereAntwort(View view);

    public abstract List<String> getRichtigeAntworten();
}
