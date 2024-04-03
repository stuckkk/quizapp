package de.fhac.quizapp;

import android.content.Context;
import android.view.View;
import android.widget.Button;

import java.util.HashMap;
import java.util.stream.Stream;

public class MultipleChoiceQuestion extends Question{
    protected final HashMap<View, Antwort> mapping;
    protected MultipleChoiceQuestion(String fragestellung, Antwort[] antworten, Context context) {
        super(fragestellung);
        Button temp;
        mapping = new HashMap<>();
        for (Antwort antwort : antworten) {
            temp = new Button(context);
            temp.setText(antwort.getText());
            this.mapping.put(temp, antwort);
        }
    }

    @Override
    protected Stream<View> getViews() {
        return mapping.keySet().stream();
    }

    @Override
    protected boolean validiereAntwort(View view) {
        Antwort antwort = this.mapping.get(view);
        return antwort != null && antwort.istKorrekt();
    }
}
