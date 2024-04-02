package de.fhac.quizapp;

import android.content.Context;
import android.widget.Button;

import java.util.Objects;
import java.util.UUID;
import java.util.stream.Stream;

public abstract class Question {
    protected String fragestellung;
    protected String uuid;

    protected Question(String fragestellung){
        this.fragestellung = fragestellung;
        this.uuid = UUID.randomUUID().toString();
    }
    protected abstract Stream<Button> getButtons(Context context);

    public String getFragestellung(){
        return this.fragestellung;
    }

    public String getUuid() {
        return uuid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Question question = (Question) o;
        return this.getUuid().equals(question.getUuid());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getFragestellung(), getUuid());
    }
}
