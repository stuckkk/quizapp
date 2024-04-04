package de.fhac.quizapp.logic.quiz;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.content.res.AppCompatResources;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import de.fhac.quizapp.R;

public class Schaetzfrage extends Question{
    private final double loesung;
    private final double toleranz;
    private final Button eingabe;
    private final EditText textfeld;
    public Schaetzfrage(String fragestellung, double loesung, double toleranz, Context context) {
        super(String.format(context.getString(R.string.fragestellung_schaetzfrage), fragestellung, toleranz * 100));
        this.loesung = loesung;
        this.toleranz = toleranz;
        this.eingabe = new Button(context);
        this.eingabe.setText(context.getResources().getString(R.string.fertig));
        this.eingabe.setBackground(AppCompatResources.getDrawable(context, R.drawable.caseborder));
        this.textfeld = new EditText(context);
        this.textfeld.setInputType(EditorInfo.TYPE_CLASS_NUMBER);
        this.textfeld.setSingleLine(true);
        this.textfeld.setHint(context.getString(R.string.hint_textfeld_frage));
    }

    @Override
    public List<View> getViews() {
        return Arrays.asList(textfeld, eingabe);
    }

    @Override
    public boolean validiereAntwort(View view) {
        try {
            double inhalt = Double.parseDouble(this.textfeld.getText().toString());
            return inhalt <= this.loesung * (1 + this.toleranz) && inhalt >= this.loesung * (1 - this.toleranz);
        }catch (NumberFormatException e){
            return false;
        }

    }

    @Override
    public List<String> getRichtigeAntworten() {
        return Collections.singletonList(Double.valueOf(this.loesung).toString());
    }
}
