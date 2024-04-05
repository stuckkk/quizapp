package de.fhac.quizapp;

import android.app.AppComponentFactory;
import android.os.Bundle;

import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;

import java.util.List;

import de.fhac.quizapp.logic.persistence.Quiz;
import de.fhac.quizapp.logic.persistence.QuizRepository;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link QuizListFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class QuizListFragment extends Fragment {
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

        QuizRepository quizRepository = new QuizRepository(getContext());

        this.quizList = quizRepository.loadQuizList();
        this.quizList.add(0, QuizFragment.getStandardQuiz());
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
            button.setBackground(AppCompatResources.getDrawable(getContext(), R.drawable.btn_selector));
            button.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 10, 0, 10);
            button.setLayoutParams(params);

            button.setOnClickListener(clickedButton -> {
                Bundle bundle = new Bundle();
                bundle.putSerializable("Quiz", quiz);

                Navigation.findNavController(view).navigate(R.id.action_quizListFragment_to_quizFragment, bundle);
            });

            view.findViewById(R.id.buttonBack).setOnClickListener(clickedButton -> {
                Navigation.findNavController(view).navigate(R.id.action_quizListFragment_to_menuFragment);
            });

            layoutQuizList.addView(button);
        });

        return view;
    }
}