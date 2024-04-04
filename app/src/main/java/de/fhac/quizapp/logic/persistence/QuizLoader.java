package de.fhac.quizapp.logic.persistence;

import android.content.Context;
import android.util.Log;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import de.fhac.quizapp.logic.quiz.Antwort;

public class QuizLoader {
    private final String FILENAME = "Data.json";
    private final Context fileContext;
    private final ObjectMapper mapper;

    public QuizLoader(Context context) {
        this.fileContext = context;
        this.mapper = new ObjectMapper();

        PolymorphicTypeValidator ptv = BasicPolymorphicTypeValidator.builder()
                .allowIfSubType("java.util.ArrayList")
                .allowIfSubType("java.util.Arrays")
                .allowIfSubType("de.fhac.quizapp.logic.persistence")
                .build();

        this.mapper.activateDefaultTyping(ptv, ObjectMapper.DefaultTyping.NON_FINAL);
        this.mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public List<Quiz> loadQuizList() {
        List<Quiz> quizList = null;

        try (FileInputStream fileInputStream = this.fileContext.openFileInput(this.FILENAME);) {
            quizList = this.mapper.readValue(fileInputStream, new TypeReference<List<Quiz>>(){});
        } catch (IOException e) {
            Log.w("Persistence", e.getMessage());

            quizList = new ArrayList<>();
        }

        return quizList;
    }

    public void saveQuiz(Quiz quiz) {
        List<Quiz> quizList = this.loadQuizList();
        quizList.add(quiz);

        try (FileOutputStream fileOutputStream = this.fileContext.openFileOutput(this.FILENAME, Context.MODE_PRIVATE)) {
            mapper.writeValue(fileOutputStream, quizList);
        } catch (IOException e) {
            Log.e("Persistence", "Quiz konnte nicht gespeichert werden");
        } catch (Exception e) {
            Log.e("Persistence", "Fehler beim Serialisieren des Quiz");
        }
    }
}
