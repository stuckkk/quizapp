package de.fhac.quizapp.logic.quiz;

import android.content.Context;

import de.fhac.quizapp.R;

public class YesNoQuestion extends MultipleChoiceQuestion{

    public YesNoQuestion(String fragestellung, boolean istWahr, Context context) {
        super(fragestellung, new Antwort[] {
                new Antwort(context.getResources().getString(R.string.ja), istWahr),
                new Antwort(context.getResources().getString(R.string.nein), !istWahr)
        }, context);
    }
}
