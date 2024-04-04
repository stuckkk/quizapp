package de.fhac.quizapp;

import android.graphics.drawable.Drawable;
import android.os.Bundle;

import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import de.fhac.quizapp.logic.persistence.Quiz;
import de.fhac.quizapp.logic.persistence.QuizLoader;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CreateQuizFragement#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CreateQuizFragement extends Fragment {
    private List<String> existingQuizNames;

    public CreateQuizFragement() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @return A new instance of fragment CreateQuizFragement.
     */

    public static CreateQuizFragement newInstance() {
        return new CreateQuizFragement();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        QuizLoader quizLoader = new QuizLoader(getContext());

        this.existingQuizNames = quizLoader.loadQuizList().stream()
                .map(Quiz::getName)
                .collect(Collectors.toList());

        this.existingQuizNames.add("Test");
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_create_quiz, container, false);

        EditText textfeld = view.findViewById(R.id.editQuizName);
        Button buttonWeiter = view.findViewById(R.id.buttonWeiter);

        textfeld.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.toString().isEmpty())
                    buttonWeiter.setVisibility(View.INVISIBLE);
                else
                    buttonWeiter.setVisibility(View.VISIBLE);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        buttonWeiter.setOnClickListener(button -> {
            String quizName = textfeld.getText().toString();

            if (this.existingQuizNames.contains(quizName)) {
                Toast.makeText(getContext(), R.string.alreadyExists, Toast.LENGTH_LONG).show();
                return;
            }

            Bundle bundle = new Bundle();
            bundle.putString("Quiz-Name", quizName);

            Navigation.findNavController(view).navigate(R.id.action_createQuizFragement_to_frageErstellen, bundle);
        });

        return view;
    }
}