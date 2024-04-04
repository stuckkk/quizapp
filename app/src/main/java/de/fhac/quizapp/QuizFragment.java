package de.fhac.quizapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import de.fhac.quizapp.logic.persistence.AntwortDto;
import de.fhac.quizapp.logic.persistence.FreitextDto;
import de.fhac.quizapp.logic.persistence.MultipleChoiceDto;
import de.fhac.quizapp.logic.persistence.QuestionDto;
import de.fhac.quizapp.logic.persistence.Quiz;
import de.fhac.quizapp.logic.persistence.QuizLoader;
import de.fhac.quizapp.logic.persistence.SchaetzfrageDto;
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

    private String name;
    private List<Question> questions;

    private int index;

    private int richtigeAntworten;
    private static final int TIMER_MILLIS = 10_000;
    private static final int TIMER_INTERVAL_MILLIS = 1_000;
    private CountDownTimer timer;
    int counter = 0;

    private HashMap<Question,String> gotRight;


    public QuizFragment() {
        this.name = "";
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

        Quiz quiz;

        if (getArguments() == null || !getArguments().containsKey("Quiz"))
            quiz = QuizFragment.getStandardQuiz();
        else
            quiz = getArguments().getSerializable("Quiz", Quiz.class);

        List<Question> questions = convertQuestionsFromDto(quiz.getQuestions());

        this.name = quiz.getName();
        this.questions = questions;
    }

    @SuppressLint("ResourceAsColor")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_quiz, container, false);

        TextView titleView = view.findViewById(R.id.fragestellungText);
        titleView.setText(this.name);
        for (int i = 0; i < questions.size();i++){
            this.gotRight.put(questions.get(i),"Falsch");
        }

        loadTimer(view);
        loadNextQuestion(view);

        return view;
    }

    private void loadTimer(View view) {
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
    }

    private void loadNextQuestion(View view) {
        ProgressBar progressBar = view.findViewById(R.id.progressBar);
        final Timer t = new Timer();

        TimerTask tt = new TimerTask() {
            @Override
            public void run() {
                counter++;
                progressBar.setProgress(counter);
                if(counter == 100){
                    t.cancel();
                    counter = 0;
                }

            }
        };
        t.schedule(tt,0,100);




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
        argumente.putSerializable("gotRight",gotRight);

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

    private List<Question> convertQuestionsFromDto(List<QuestionDto> questionDtoList) {
        final ArrayList<Question> questionList = new ArrayList<>();

        questionDtoList.forEach(questionDto -> {
            MultipleChoiceDto multipleChoiceDto;

            switch (questionDto.getType()) {
                case "yes-no":
                     multipleChoiceDto = (MultipleChoiceDto) questionDto;
                     questionList.add(new YesNoQuestion(
                             multipleChoiceDto.getFragestellung(),
                             multipleChoiceDto.getAntworten().stream()
                                     .filter(antwortDto -> antwortDto.getText().equals("Ja"))
                                     .findFirst()
                                     .get()
                                     .istKorrekt(),
                             getContext()
                     ));
                     break;
                case "multiple-choice":
                    multipleChoiceDto = (MultipleChoiceDto) questionDto;
                    questionList.add(new MultipleChoiceQuestion(
                            multipleChoiceDto.getFragestellung(),
                            multipleChoiceDto.getAntworten().stream()
                                    .map(antwortDto -> new Antwort(antwortDto.getText(), antwortDto.istKorrekt()))
                                    .toArray(Antwort[]::new),
                            getContext()
                    ));
                    break;
                case "freitext":
                    FreitextDto freitextDto = (FreitextDto) questionDto;
                    questionList.add(new Freitextfrage(
                            freitextDto.getFragestellung(),
                            freitextDto.getLoesung(),
                            getContext()
                    ));
                    break;
                case "schaetzfrage":
                    SchaetzfrageDto schaetzfrageDto = (SchaetzfrageDto) questionDto;
                    questionList.add(new Schaetzfrage(
                            schaetzfrageDto.getFragestellung(),
                            schaetzfrageDto.getLoesung(),
                            schaetzfrageDto.getToleranz(),
                            getContext()
                    ));
                    break;
            }
        });

        return questionList;
    }

    public static Quiz getStandardQuiz() {
        ArrayList<QuestionDto> questions = new ArrayList<>();
        questions.add(new MultipleChoiceDto("yes-no", "Ist das eine Frage?", Arrays.asList(new AntwortDto("Ja", true), new AntwortDto("Nein", false))));
        questions.add(new MultipleChoiceDto("yes-no", "Ist der Himmel grün?", Arrays.asList(new AntwortDto("Ja", false), new AntwortDto("Nein", true))));
        questions.add(new MultipleChoiceDto("multiple-choice", "Wie heißt der Kanzler von Deutschland?", Arrays.asList(
                new AntwortDto("Olaf Scholz", true),
                new AntwortDto("Moritz Mathieu", true),
                new AntwortDto("Christian Lindner", false),
                new AntwortDto("Helene Fischer", false)
        )));
        questions.add(new FreitextDto("freitext", "Woraus besteht ein Diamant?", "Kohlenstoff"));
        questions.add(new SchaetzfrageDto("schaetzfrage", "Wie viele Einwohner hat DE?", 83_000_000, 0.1));

        return new Quiz("Standard Quiz", questions);
    }
}