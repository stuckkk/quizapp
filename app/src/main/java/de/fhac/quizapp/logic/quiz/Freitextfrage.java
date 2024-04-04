package de.fhac.quizapp.logic.quiz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.content.res.AppCompatResources;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import de.fhac.quizapp.R;

public class Freitextfrage extends Question{
    private final String loesung;
    private final Button eingabe;
    private final EditText textfeld;

    public Freitextfrage(String fragestellung, String loesung, Context context) throws IllegalArgumentException{
        super(fragestellung);
        if(loesung == null || loesung.isEmpty()){
            throw new IllegalArgumentException("String der Lösung ist null oder leer.");
        }
        this.loesung = loesung;
        this.eingabe = new Button(context);
        this.eingabe.setText(context.getResources().getString(R.string.fertig));
        this.eingabe.setBackground(AppCompatResources.getDrawable(context, R.drawable.caseborder));
        this.textfeld = new EditText(context);
        this.textfeld.setSingleLine(true);
        this.textfeld.setHint(context.getString(R.string.hint_textfeld_frage));
    }

    @Override
    public List<View> getViews() {
        return Arrays.asList(textfeld, eingabe);
    }

    @Override
    public boolean validiereAntwort(View view) {
        return textfeld.getText().toString().equalsIgnoreCase(this.loesung);
    }

    @Override
    public List<String> getRichtigeAntworten() {
        return Collections.singletonList(this.loesung);
    }
}
