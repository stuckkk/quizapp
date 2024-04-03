package de.fhac.quizapp;

import android.view.View;

import java.util.stream.Stream;

public abstract class Question {
    protected String fragestellung;

    protected Question(String fragestellung){
        this.fragestellung = fragestellung;
    }
    protected abstract Stream<View> getViews();

    public String getFragestellung(){
        return this.fragestellung;
    }

    protected abstract boolean validiereAntwort(View view);
}
