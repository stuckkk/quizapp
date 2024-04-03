package de.fhac.quizapp.logic.quiz;

import android.content.Context;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.content.res.AppCompatResources;

import java.util.HashMap;
import java.util.stream.Stream;

import de.fhac.quizapp.R;

public class MultipleChoiceQuestion extends Question{
    protected final HashMap<View, Antwort> mapping;

    protected MultipleChoiceQuestion(String fragestellung, Antwort[] antworten, Context context) {
        super(fragestellung);
        Button temp;
        mapping = new HashMap<>();
        for (Antwort antwort : antworten) {
            temp = new Button(context);
            temp.setText(antwort.getText());
           // temp.setBackground(AppCompatResources.getDrawable(context, R.drawable.btn_selector));
            this.mapping.put(temp, antwort);
        }
    }

    @Override
    public Stream<View> getViews() {
        return mapping.keySet().stream();
    }

    @Override
    public boolean validiereAntwort(View view) {
        Antwort antwort = this.mapping.get(view);

        if (antwort == null)
            return false;

        return antwort.istKorrekt();
    }
}
