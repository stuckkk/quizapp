package de.fhac.quizapp.logic.persistence;

import android.content.Context;
import android.util.Log;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import de.fhac.quizapp.logic.quiz.Antwort;

public class QuizLoader {
    private final String FILENAME = "Quizzes.json";
    private final Context fileContext;

    public QuizLoader(Context context) {
        this.fileContext = context;
    }

    public List<Quiz> loadQuizzes() {
        List<Quiz> quizList = null;

        try {
            ObjectMapper mapper = new ObjectMapper();
            quizList = Arrays.asList(mapper.readValue(this.fileContext.openFileInput(this.FILENAME), Quiz.class));// new TypeReference<List<Quiz>>(){});
        } catch (Exception e) {
            Log.w("Persistence", "Keine Quizzes gefunden");

            quizList = Collections.singletonList(new Quiz(
                    "Quiz",
                    Collections.singletonList(new QuestionDto(
                            "yes-no",
                            "Ist das eine Frage?",
                            Arrays.asList(
                                    new Antwort("Ja", true),
                                    new Antwort("Nein", false)
                            )
                    ))
            ));
        }

        return quizList;
    }

    public void saveQuiz(Quiz quiz) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.writeValue(this.fileContext.openFileOutput(this.FILENAME, Context.MODE_PRIVATE), quiz);
        } catch (Exception e) {
            Log.e("Persistence", "Quiz konnte nicht gespeichert werden");
        }
    }
}
