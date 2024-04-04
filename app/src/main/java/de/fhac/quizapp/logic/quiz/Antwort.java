package de.fhac.quizapp.logic.quiz;

public class Antwort {
    private final String text;
    private final boolean istKorrekt;

    public Antwort(String text, boolean istKorrekt)
    {
        this.text = text;
        this.istKorrekt = istKorrekt;
    }

    public String getText() {
        return text;
    }

    public boolean istKorrekt() {
        return istKorrekt;
    }
}
