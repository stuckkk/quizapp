package de.fhac.quizapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.HashMap;

import de.fhac.quizapp.logic.persistence.QuestionDto;
import de.fhac.quizapp.logic.persistence.Quiz;
import de.fhac.quizapp.logic.persistence.QuizLoader;
import de.fhac.quizapp.logic.quiz.Antwort;
import de.fhac.quizapp.logic.quiz.Freitextfrage;
import de.fhac.quizapp.logic.quiz.MultipleChoiceQuestion;
import de.fhac.quizapp.logic.quiz.Question;
import de.fhac.quizapp.logic.quiz.Schaetzfrage;
import de.fhac.quizapp.logic.quiz.YesNoQuestion;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link QuizFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class QuizFragment extends Fragment {
    private final ArrayList<Question> questions;

    private int index;

    private int richtigeAntworten;
    private static final int TIMER_MILLIS = 10_000;
    private static final int TIMER_INTERVAL_MILLIS = 1_000;
    private CountDownTimer timer;

    private HashMap<Question,String> gotRight;



    public QuizFragment() {
        this.questions = new ArrayList<>();
        this.index = 0;
        this.richtigeAntworten = 0;
        this.gotRight = new HashMap<>();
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

        this.questions.add(new YesNoQuestion("Ist das eine Frage?", true, getContext()));
        this.questions.add(new YesNoQuestion("Ist der Himmel grün?", false, getContext()));
        this.questions.add(new MultipleChoiceQuestion("Wie heißt der Kanzler von Deutschland?", new Antwort[] {
                new Antwort("Olaf Scholz", true),
                new Antwort("Moritz Mathieu", true),
                new Antwort("Christian Lindner", false),
                new Antwort("Helene Fischer", false)
        }, getContext()));
        this.questions.add(new Freitextfrage("Was ist Herr Mathieu", "Bundeskanzler", getContext()));
        this.questions.add(new Schaetzfrage("Wie viele Einwohner hat DE?", 83_000_000., .1, getContext()));
    }

    @SuppressLint("ResourceAsColor")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_quiz, container, false);

         this.timer = new CountDownTimer(TIMER_MILLIS, TIMER_INTERVAL_MILLIS) {
            TextView textView;
            @Override
            public void onTick(long millisUntilFinished) {
                textView = view.findViewById(R.id.anzeigeTimer);
                textView.setText(String.valueOf((millisUntilFinished / 1000) + 1));
            }

            @Override
            public void onFinish() {
                loadNextQuestion(view);
            }
        };


        String quizName = getArguments().getString("Quiz-Name", "Quiz");
        TextView titleView = view.findViewById(R.id.fragestellungText);

        titleView.setText(quizName);

        loadNextQuestion(view);

        return view;
    }

    private void loadNextQuestion(View view) {
        timer.cancel();
        clearView(view);
        Question question = getCurrentQuestion();

        if (question == null) {
            showResults(view);
            return;
        }
        timer.start();

        TextView textFragestellung = view.findViewById(R.id.fragestellungText);
        textFragestellung.setText(question.getFragestellung());

        LinearLayout layout = view.findViewById(R.id.antwortenContainer);
        question.getViews().forEach(button -> {
            layout.addView(button);
            if(button instanceof Button){
                button.setOnClickListener(clickedView -> {
                    if (question.validiereAntwort(clickedView)) {
                        this.gotRight.put(question,"Richtig");
                        richtigeAntworten++;
                    } else {
                        this.gotRight.put(question,"Falsch");
                    }

                    loadNextQuestion(view);
                });
            }
        });
    }

    private void showResults(View view) {
        Bundle argumente = new Bundle();
        argumente.putInt("richtigeAntworten", this.richtigeAntworten);
        argumente.putInt("anzahlFragen", this.questions.size());
        argumente.putSerializable("gotRight",this.gotRight);


        Navigation.findNavController(view).navigate(R.id.action_quizFragment_to_resultFragment, argumente);
    }

    private void clearView(View view) {
        TextView textFragestellung = view.findViewById(R.id.fragestellungText);
        textFragestellung.setText(null);

        LinearLayout layout = view.findViewById(R.id.antwortenContainer);
        layout.removeAllViews();
    }

    private Question getCurrentQuestion() {
        if (index == this.questions.size())
            return null;

        return this.questions.get(index++);
    }
}