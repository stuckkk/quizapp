package de.fhac.quizapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.Button;
import android.widget.LinearLayout;

import java.util.stream.Stream;

public class YesNoQuestion extends Question{

    public YesNoQuestion(String fragestellung){
        super(fragestellung);
    }

    @SuppressLint("ResourceAsColor")
    @Override
    protected Stream<Button> getButtons(Context context) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
        );
        Button ja = new Button(context);
        Button nein = new Button(context);
        ja.setText(R.string.ja);
        nein.setText(R.string.nein);
        Stream<Button> result = Stream.of(ja, nein);
        result.forEach(button -> button.setLayoutParams(params));
        result.forEach(button -> button.setBackgroundColor(R.color.buttonColor));
        result.forEach(button -> button.setTextColor(R.color.buttonFontColor));
        return result;
    }

}
