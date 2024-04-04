package de.fhac.quizapp;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import de.fhac.quizapp.logic.persistence.AntwortDto;
import de.fhac.quizapp.logic.persistence.FreitextDto;
import de.fhac.quizapp.logic.persistence.MultipleChoiceDto;
import de.fhac.quizapp.logic.persistence.QuestionDto;
import de.fhac.quizapp.logic.persistence.Quiz;
import de.fhac.quizapp.logic.persistence.QuizLoader;
import de.fhac.quizapp.logic.quiz.Antwort;
import de.fhac.quizapp.logic.quiz.Freitextfrage;
import de.fhac.quizapp.logic.quiz.MultipleChoiceQuestion;
import de.fhac.quizapp.logic.quiz.YesNoQuestion;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link QuizListFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class QuizListFragment extends Fragment {
    private QuizLoader quizLoader;
    private List<Quiz> quizList;

    public QuizListFragment() {
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @return A new instance of fragment quizListFragment.
     */
    public static QuizListFragment newInstance() {
        return new QuizListFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        this.quizLoader = new QuizLoader(getContext());

        ArrayList<QuestionDto> questions = new ArrayList<>();
        questions.add(new MultipleChoiceDto("yes-no", "Ist das eine Frage?", Arrays.asList(new AntwortDto("Ja", true), new AntwortDto("Nein", false))));
        questions.add(new MultipleChoiceDto("yes-no", "Ist der Himmel grün?", Arrays.asList(new AntwortDto("Ja", false), new AntwortDto("Nein", true))));
        questions.add(new MultipleChoiceDto("multiple-choice", "Wie heißt der Kanzler von Deutschland?", Arrays.asList(
                new AntwortDto("Olaf Scholz", true),
                new AntwortDto("Moritz Mathieu", true),
                new AntwortDto("Christian Lindner", false),
                new AntwortDto("Helene Fischer", false)
        )));
        questions.add(new FreitextDto("freitext", "Was ist Herr Mathieu", "Bundeskanzler"));

        quizLoader.saveQuiz(new Quiz("Standard Quiz", questions));
        this.quizList = quizLoader.loadQuizList();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_quiz_list, container, false);

        LinearLayout layoutQuizList = view.findViewById(R.id.layout_quiz_list);

        quizList.forEach(quiz -> {
            Button button = new Button(getContext());

            button.setText(quiz.getName());
            button.setTextAlignment(View.TEXT_ALIGNMENT_VIEW_START);

            button.setOnClickListener(clickedButton -> {
                Bundle bundle = new Bundle();
                bundle.putSerializable("Quiz", quiz);

                Navigation.findNavController(view).navigate(R.id.action_quizListFragment_to_quizFragment, bundle);
            });

            layoutQuizList.addView(button);
        });

        return view;
    }
}