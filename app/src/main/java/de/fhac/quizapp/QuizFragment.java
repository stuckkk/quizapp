package de.fhac.quizapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link QuizFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class QuizFragment extends Fragment {

    private final ArrayList<Question> questions;

    public QuizFragment() {
        this.questions = new ArrayList<>();
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     * @return A new instance of fragment QuizFragment.
     */
    public static QuizFragment newInstance() {
        return new QuizFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @SuppressLint("ResourceAsColor")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_quiz, container, false);

        Question question = new YesNoQuestion("Ist das eine Frage?", true);

        TextView textFragestellung = view.findViewById(R.id.fragestellungText);
        textFragestellung.setText(question.getFragestellung());

        LinearLayout layout = view.findViewById(R.id.antwortenContainer);
        question.getButtons(getContext()).forEach(button -> {
            // TODO: Button konfigurieren
            button.setBackgroundColor(R.color.buttonColor);
            button.setTextColor(R.color.buttonFontColor);

            layout.addView(button);
        });

        return view;
    }
}