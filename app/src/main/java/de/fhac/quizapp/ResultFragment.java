package de.fhac.quizapp;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import de.fhac.quizapp.logic.quiz.Question;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import de.fhac.quizapp.logic.quiz.Question;


public class ResultFragment extends Fragment {
    public ResultFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_result, container, false);

        view.findViewById(R.id.button_menu).setOnClickListener(button -> {
            Navigation.findNavController(view).navigate(R.id.action_resultFragment_to_menuFragment);
        });

        TextView textAbsolut = view.findViewById(R.id.result_absolute);
        TextView textRelativ = view.findViewById(R.id.result_relative);

        final int richtigeAntworten = getArguments().getInt("richtigeAntworten", 0);
        final int anzahlFragen = getArguments().getInt("anzahlFragen", 0);

        textAbsolut.setText(getString(R.string.ergebnis, richtigeAntworten, anzahlFragen));
        textRelativ.setText(getString(R.string.prozente, 100. * richtigeAntworten / anzahlFragen));


        HashMap<Question, String> selects = (HashMap)getArguments().getSerializable("gotRight");

        for(Map.Entry<Question, String> entry : selects.entrySet()) {
            Question key = entry.getKey();
            String value = entry.getValue();

            TextView detail= new TextView(getContext());
            if (Objects.equals(value, "Richtig")){
                detail.setText(String.format(getContext().getString(R.string.detailsT),key.getFragestellung(),value));
            } else {
                String rightAnswer = key.getRichtigeAntworten().toString();
                detail.setText(String.format(getContext().getString(R.string.detailsF), key.getFragestellung(), value, rightAnswer.substring(1,rightAnswer.length()-1)));
            }
            LinearLayout layout = view.findViewById(R.id.Resultdetails);
            layout.addView(detail);
        }

        /*
        HashMap gotRight = null;
        if (getArguments().getSerializable("gotRight") instanceof HashMap){
            gotRight = (HashMap)getArguments().getSerializable("gotRight");
        }

        assert gotRight != null;
        for (Map.Entry<Question,String> entry: gotRight.entrySet()) {

            TextView question1 = new TextView(getContext());
            question1.setText("String");
        }

         */

        return view;
    }
}