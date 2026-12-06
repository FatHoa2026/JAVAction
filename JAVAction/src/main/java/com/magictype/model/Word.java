package com.magictype.model;

/**
 * Một từ khóa Java kèm nghĩa tiếng Việt. `tier` là độ khó (1 dễ, 3 khó).
 */
public class Word {
    public final int tier;
    public final String text, meaning;

    public Word(int tier, String text, String meaning) {
        this.tier = tier;
        this.text = text;
        this.meaning = meaning;
    }
}
