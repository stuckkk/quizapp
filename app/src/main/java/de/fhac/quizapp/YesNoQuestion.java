package de.fhac.quizapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.Button;

import java.util.stream.Stream;

public class YesNoQuestion extends Question{

    public YesNoQuestion(String fragestellung){
        super(fragestellung);
    }

    @SuppressLint("ResourceAsColor")
    @Override
    protected Stream<Button> getButtons(Context context) {
        Button ja = new Button(context);
        Button nein = new Button(context);

        ja.setText(R.string.ja);
        nein.setText(R.string.nein);

        Stream<Button> result = Stream.of(ja, nein);
        return result;
    }

}
