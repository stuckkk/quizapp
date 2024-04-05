package de.fhac.quizapp;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.os.Bundle;

import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import java.util.*;

import de.fhac.quizapp.logic.persistence.*;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FrageErstellenFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FrageErstellenFragment extends Fragment {
    private Quiz quiz;

    private PopupWindow popup;
    private LinearLayout questionListe;

    public FrageErstellenFragment() {
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     * @return A new instance of fragment FrageErstellen.
     */
    public static FrageErstellenFragment newInstance() {
        return new FrageErstellenFragment();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        assert getArguments() != null;
        String quizName = getArguments().getString("Quiz-Name", "Quiz");
        this.quiz = new Quiz(quizName, new ArrayList<>());
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_frage_erstellen, container, false);

        this.questionListe = view.findViewById(R.id.fragenListe);

        // MENÜ BUTTONS
        view.findViewById(R.id.freitextfrage).setOnClickListener(button -> {
            View content = createPopupWindow("Freitext");
            LinearLayout layout = content.findViewById(R.id.layoutAttributes);

            EditText antwort = new EditText(layout.getContext());
            antwort.setHint("Lösung");
            layout.addView(antwort);

            content.findViewById(R.id.buttonFrageErstellen).setOnClickListener(clickedButton -> {
                EditText fragenstellung = content.findViewById(R.id.editQuestion);

                if (!fragenstellung.getText().toString().isEmpty() && !antwort.getText().toString().isEmpty()) {
                    this.addQuestion(new FreitextDto(
                            fragenstellung.getText().toString(),
                            antwort.getText().toString()
                    ), "Freitext");
                }
            });
        });

        view.findViewById(R.id.jaNeinFrage).setOnClickListener(button -> {
            View content = createPopupWindow("Ja-Nein Frage");
            LinearLayout layout = content.findViewById(R.id.layoutAttributes);

            CheckBox checkBox = new CheckBox(layout.getContext());
            checkBox.setText("Ist Korrekt ?");
            layout.addView(checkBox);

            content.findViewById(R.id.buttonFrageErstellen).setOnClickListener(clickedButton -> {
                EditText fragenstellung = content.findViewById(R.id.editQuestion);

                if (!fragenstellung.getText().toString().isEmpty()) {
                    this.addQuestion(new MultipleChoiceDto(
                            "yes-no",
                            fragenstellung.getText().toString(),
                            Arrays.asList(
                                    new AntwortDto("Ja", checkBox.isChecked()),
                                    new AntwortDto("Nein", !checkBox.isChecked())
                            )
                    ), "Ja-Nein");
                }
            });
        });

        view.findViewById(R.id.schaetzfrage).setOnClickListener(button -> {
            View content = createPopupWindow("Schätzfrage");
            LinearLayout layout = content.findViewById(R.id.layoutAttributes);

            EditText antwort = new EditText(layout.getContext());
            antwort.setHint("Lösung");
            layout.addView(antwort);

            EditText toleranz = new EditText(layout.getContext());
            toleranz.setHint("Toleranz");
            layout.addView(toleranz);

            content.findViewById(R.id.buttonFrageErstellen).setOnClickListener(clickedButton -> {
                EditText fragenstellung = content.findViewById(R.id.editQuestion);

                if (!fragenstellung.getText().toString().isEmpty() &&
                        !antwort.getText().toString().isEmpty() &&
                        !toleranz.getText().toString().isEmpty()
                ) {
                    this.addQuestion(new SchaetzfrageDto(
                            fragenstellung.getText().toString(),
                            Double.parseDouble(antwort.getText().toString()),
                            Double.parseDouble(toleranz.getText().toString())
                    ), "Schätzfrage");
                }
            });
        });

        view.findViewById(R.id.multiplechoice).setOnClickListener(button -> {
            Map<EditText, CheckBox> answers = new HashMap<>();

            View content = createPopupWindow("Multiple Choice");
            LinearLayout layout = content.findViewById(R.id.layoutAttributes);

            LinearLayout antwortLayout = new LinearLayout(getContext());
            antwortLayout.setOrientation(LinearLayout.VERTICAL);
            layout.addView(antwortLayout);

            Button buttonNeueAntwort = new Button(getContext());
            buttonNeueAntwort.setText("Neue Antwort");
            buttonNeueAntwort.setOnClickListener(clickedButton -> addQuestionToLayout(antwortLayout, answers));
            layout.addView(buttonNeueAntwort);

            content.findViewById(R.id.buttonFrageErstellen).setOnClickListener(clickedButton -> {
                EditText fragenstellung = content.findViewById(R.id.editQuestion);

                if (!fragenstellung.getText().toString().isEmpty() && !answers.isEmpty()) {
                    ArrayList<AntwortDto> antworten = new ArrayList<>();

                    answers.forEach((editText, checkBox) -> {
                        if (!editText.getText().toString().isEmpty())
                            antworten.add(new AntwortDto(editText.getText().toString(), checkBox.isChecked()));
                    });

                    if (antworten.size() != answers.size())
                        return;

                    this.addQuestion(new MultipleChoiceDto(
                            fragenstellung.getText().toString(),
                            antworten
                    ), "Multiple-Choice");
                }
            });
        });

        // CONTROL BUTTONS
        view.findViewById(R.id.fertig).setOnClickListener(button -> {
            if (this.quiz.getQuestions().isEmpty()) {
                Toast.makeText(getContext(), "Noch keine Fragen erstellt", Toast.LENGTH_LONG).show();
                return;
            }

            QuizRepository quizRepository = new QuizRepository(getContext());
            quizRepository.saveQuiz(this.quiz);

            Navigation.findNavController(view).navigate(R.id.action_frageErstellen_to_menuFragment);
        });

        view.findViewById(R.id.button_to_menu).setOnClickListener(button -> Navigation.findNavController(view).navigate(R.id.action_frageErstellen_to_menuFragment));

        return view;
    }

    private View createPopupWindow(String titel) {
        this.popup = new PopupWindow();
        this.popup.setWidth(ViewGroup.LayoutParams.WRAP_CONTENT);
        this.popup.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        this.popup.setBackgroundDrawable(AppCompatResources.getDrawable(requireContext(), R.drawable.popup));
        this.popup.setFocusable(true);

        View contentView = getLayoutInflater().inflate(R.layout.popup_frage_erstellen, null);

        TextView fragenart = contentView.findViewById(R.id.textFragenart);
        fragenart.setText(titel);

        this.popup.setContentView(contentView);
        this.popup.showAsDropDown(requireView().findViewById(R.id.popupLayout));

        return contentView;
    }

    @SuppressLint("ResourceAsColor")
    private void addQuestion(QuestionDto question, String typ) {
        this.quiz.getQuestions().add(question);

        TextView frage = new TextView(getContext());
        frage.setText(String.format("%s (%s)", question.getFragestellung(), typ));
        frage.setTextColor(R.color.black);
        frage.setTypeface(frage.getTypeface(), Typeface.BOLD);
        frage.setTextSize(12);

        this.questionListe.addView(frage);
        popup.dismiss();
    }

    private void addQuestionToLayout(LinearLayout layout, Map<EditText, CheckBox> answers) {
        LinearLayout answerLayout = new LinearLayout(getContext());
        answerLayout.setOrientation(LinearLayout.HORIZONTAL);

        EditText answer = new EditText(getContext());
        answer.setHint("Antwort");
        answer.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1.0f
        ));
        answerLayout.addView(answer);

        CheckBox isCorrect = new CheckBox(getContext());
        isCorrect.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                0f
        ));
        answerLayout.addView(isCorrect);

        layout.addView(answerLayout);
        answers.put(answer, isCorrect);
    }
}