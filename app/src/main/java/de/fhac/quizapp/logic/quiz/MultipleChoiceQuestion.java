package de.fhac.quizapp.logic.quiz;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.content.res.AppCompatResources;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import de.fhac.quizapp.R;

public class MultipleChoiceQuestion extends Question{
    protected final HashMap<View, Antwort> mapping;

    public MultipleChoiceQuestion(String fragestellung, Antwort[] antworten, Context context) throws IllegalArgumentException{
        super(fragestellung);
        if(antworten == null || antworten.length == 0){
            throw new IllegalArgumentException("Antworten Array ist null oder leer.");
        }
        Button temp;
        mapping = new HashMap<>();
        for (Antwort antwort : antworten) {
            temp = new Button(context);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 10, 0, 10);
            temp.setLayoutParams(params);

            temp.setText(antwort.getText());
            temp.setBackground(AppCompatResources.getDrawable(context, R.drawable.caseborder));
            this.mapping.put(temp, antwort);
        }
    }

    @Override
    public List<View> getViews() {
        return new ArrayList<>(mapping.keySet());
    }

    @Override
    public boolean validiereAntwort(View view) {
        Antwort antwort = this.mapping.get(view);

        if (antwort == null) {
            return false;
        }

        return antwort.istKorrekt();
    }

    @Override
    public List<String> getRichtigeAntworten() {
        return mapping.values().stream().filter(Antwort::istKorrekt).map(Antwort::getText).collect(Collectors.toList());
    }
}
