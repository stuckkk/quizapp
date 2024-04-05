package de.fhac.quizapp;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class MenuFragment extends Fragment {


    public MenuFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_menu, container, false);
    }
    public void onResume() {

        super.onResume();

        Button myButton = requireView().findViewById(R.id.play);

        myButton.setOnClickListener(v -> {
            NavController navC = Navigation.findNavController(v);
            navC.navigate(R.id.action_menuFragment_to_quizFragment);
        });

        requireView().findViewById(R.id.button5).setOnClickListener(button -> Navigation.findNavController(requireView()).navigate(R.id.action_menuFragment_to_quizListFragment));

        requireView().findViewById(R.id.hinzufuegen).setOnClickListener(button -> Navigation.findNavController(requireView()).navigate(R.id.action_menuFragment_to_createQuizFragement));
    }
}