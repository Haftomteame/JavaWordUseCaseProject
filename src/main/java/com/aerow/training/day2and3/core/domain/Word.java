package com.aerow.training.day2and3.core.domain;

/**
 * Ceci est un mot, à vous de l'enrichir avec ce qui est demandé
 */
public class Word {
    private final String id;
    private final String value;
    private final int length;
    private final int capitalLetters;

    public Word(String id, String value, int length, int capitalLetters) {
        this.id = id;
        this.value = value;
        this.length = length;
        this.capitalLetters = capitalLetters;
    }

    public String id() {
        return id;
    }

    public String value() {
        return value;
    }

    public int length() {
        return length;
    }

    public int capitalLetters() {
        return capitalLetters;
    }
}
