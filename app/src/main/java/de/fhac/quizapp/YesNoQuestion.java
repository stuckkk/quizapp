package de.fhac.quizapp;

import android.content.Context;

public class YesNoQuestion extends MultipleChoiceQuestion{

    public YesNoQuestion(String fragestellung, boolean istWahr, Context context) {
        super(fragestellung, new Antwort[] {
                new Antwort(context.getResources().getString(R.string.ja), istWahr),
                new Antwort(context.getResources().getString(R.string.nein), !istWahr)
        }, context);
    }
}
