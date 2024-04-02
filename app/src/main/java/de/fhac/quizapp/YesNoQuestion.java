package de.fhac.quizapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.Button;

import java.util.HashMap;
import java.util.stream.Stream;

public class YesNoQuestion extends Question{
    private Button ja;
    private Button nein;
    private final HashMap<Button, Antwort> mapping;

    public YesNoQuestion(String fragestellung, boolean istWahr){
        super(fragestellung);
        this.antworten = new Antwort[]{new Antwort("JA", istWahr),
                               new Antwort("NEIN", !istWahr)};
        this.mapping = new HashMap<>();
        this.mapping.put(ja, antworten[0]);
        this.mapping.put(nein, antworten[1]);
    }

    @SuppressLint("ResourceAsColor")
    @Override
    protected Stream<Button> getButtons(Context context) {
        ja = new Button(context);
        nein = new Button(context);

        ja.setText(R.string.ja);
        nein.setText(R.string.nein);

        return Stream.of(ja, nein);
    }

    public Antwort getAntwortVonButton(Button b){
        return this.mapping.get(b);
    }

}
