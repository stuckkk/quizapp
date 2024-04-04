package de.fhac.quizapp;

import static android.content.Context.LAYOUT_INFLATER_SERVICE;
import static androidx.core.content.ContextCompat.getSystemService;

import android.os.Bundle;

import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import android.view.Gravity;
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

import com.google.android.material.chip.Chip;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

import de.fhac.quizapp.logic.persistence.AntwortDto;
import de.fhac.quizapp.logic.persistence.FreitextDto;
import de.fhac.quizapp.logic.persistence.MultipleChoiceDto;
import de.fhac.quizapp.logic.persistence.QuestionDto;
import de.fhac.quizapp.logic.persistence.Quiz;
import de.fhac.quizapp.logic.persistence.QuizLoader;
import de.fhac.quizapp.logic.persistence.SchaetzfrageDto;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link FrageErstellen#newInstance} factory method to
 * create an instance of this fragment.
 */
public class FrageErstellen extends Fragment {
    private Quiz quiz;

    public FrageErstellen() {
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     * @return A new instance of fragment FrageErstellen.
     */
    public static FrageErstellen newInstance() {
        return new FrageErstellen();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String quizName = getArguments().getString("Quiz-Name", "Quiz");
        this.quiz = new Quiz(quizName, new ArrayList<>());
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_frage_erstellen, container, false);

        LinearLayout quizListe = view.findViewById(R.id.fragenListe);

        view.findViewById(R.id.freitextfrage).setOnClickListener(button -> {
            PopupWindow popup = createPopupWindow("Freitext");
            View content = popup.getContentView();
            LinearLayout layout = content.findViewById(R.id.layoutAttributes);

            EditText antwort = new EditText(layout.getContext());
            antwort.setHint("Lösung");
            layout.addView(antwort);

            content.findViewById(R.id.buttonFrageErstellen).setOnClickListener(clickedButton -> {
                EditText fragenstellung = content.findViewById(R.id.editQuestion);

                if (!fragenstellung.getText().toString().isEmpty() && !antwort.getText().toString().isEmpty()) {
                    this.quiz.getQuestions().add(new FreitextDto(
                            "freitext",
                            fragenstellung.getText().toString(),
                            antwort.getText().toString()
                    ));

                    TextView frage = new TextView(getContext());
                    frage.setText(String.format("%s (%s)", fragenstellung.getText().toString(), "Freitext"));
                    frage.setTextSize(12);

                    quizListe.addView(frage);
                    popup.dismiss();
                }
            });
        });

        view.findViewById(R.id.jaNeinFrage).setOnClickListener(button -> {
            PopupWindow popup = createPopupWindow("Ja-Nein Frage");
            View content = popup.getContentView();
            LinearLayout layout = content.findViewById(R.id.layoutAttributes);

            layout.setOrientation(LinearLayout.HORIZONTAL);

            CheckBox checkBox = new CheckBox(layout.getContext());
            checkBox.setText("Ist Korrekt ?");
            layout.addView(checkBox);

            content.findViewById(R.id.buttonFrageErstellen).setOnClickListener(clickedButton -> {
                EditText fragenstellung = content.findViewById(R.id.editQuestion);

                if (!fragenstellung.getText().toString().isEmpty()) {
                    this.quiz.getQuestions().add(new MultipleChoiceDto(
                            "yes-no",
                            fragenstellung.getText().toString(),
                            Arrays.asList(
                                    new AntwortDto("Ja", checkBox.isChecked()),
                                    new AntwortDto("Nein", !checkBox.isChecked())
                            )
                    ));

                    TextView frage = new TextView(getContext());
                    frage.setText(String.format("%s (%s)", fragenstellung.getText().toString(), "Ja/Nein"));
                    frage.setTextSize(12);

                    quizListe.addView(frage);

                    popup.dismiss();
                }
            });
        });

        view.findViewById(R.id.schaetzfrage).setOnClickListener(button -> {
            PopupWindow popup = createPopupWindow("Schätzfrage");
            View content = popup.getContentView();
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
                    this.quiz.getQuestions().add(new SchaetzfrageDto(
                            "schaetzfrage",
                            fragenstellung.getText().toString(),
                            Double.parseDouble(antwort.getText().toString()),
                            Double.parseDouble(toleranz.getText().toString())
                    ));

                    TextView frage = new TextView(getContext());
                    frage.setText(String.format("%s (%s)", fragenstellung.getText().toString(), "Schätzung"));
                    frage.setTextSize(12);

                    quizListe.addView(frage);
                    popup.dismiss();
                }
            });
        });

        view.findViewById(R.id.multiplechoice).setOnClickListener(button -> {
            PopupWindow popup = createPopupWindow("Multiple Choice");
            View content = popup.getContentView();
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
                    this.quiz.getQuestions().add(new SchaetzfrageDto(
                            "schaetzfrage",
                            fragenstellung.getText().toString(),
                            Double.parseDouble(antwort.getText().toString()),
                            Double.parseDouble(toleranz.getText().toString())
                    ));

                    TextView frage = new TextView(getContext());
                    frage.setText(String.format("%s (%s)", fragenstellung.getText().toString(), "Multiple-Choice"));
                    frage.setTextSize(12);

                    quizListe.addView(frage);
                    popup.dismiss();
                }
            });
        });

        view.findViewById(R.id.fertig).setOnClickListener(button -> {
            if (this.quiz.getQuestions().isEmpty()) {
                Toast.makeText(getContext(), "Noch keine Fragen erstellt", Toast.LENGTH_LONG).show();
                return;
            }

            QuizLoader quizLoader = new QuizLoader(getContext());
            quizLoader.saveQuiz(this.quiz);

            Navigation.findNavController(view).navigate(R.id.action_frageErstellen_to_menuFragment);
        });

        return view;
    }

    private PopupWindow createPopupWindow(String titel) {
        PopupWindow popupWindow = new PopupWindow();
        popupWindow.setWidth(ViewGroup.LayoutParams.WRAP_CONTENT);
        popupWindow.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        popupWindow.setBackgroundDrawable(AppCompatResources.getDrawable(getContext(), R.drawable.popup));
        popupWindow.setFocusable(true);

        View contentView = getLayoutInflater().inflate(R.layout.popup_frage_erstellen, null);

        TextView fragenart = contentView.findViewById(R.id.textFragenart);
        fragenart.setText(titel);

        popupWindow.setContentView(contentView);
        popupWindow.showAsDropDown(getView().findViewById(R.id.popupLayout));

        return popupWindow;
    }
}