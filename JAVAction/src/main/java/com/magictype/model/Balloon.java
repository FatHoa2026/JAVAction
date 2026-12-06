package com.magictype.model;

import java.awt.Color;

/**
 * Quả bóng bay mang một từ khóa.
 */
public class Balloon extends Typable {
    public final Word word;
    public final Enemy owner;
    public final Color color;
    public double offX, offY, w, h = 40;
    public boolean popped = false;

    public Balloon(Word word, Enemy owner, Color color) {
        super(word.text);
        this.word = word;
        this.owner = owner;
        this.color = color;
    }

    public double cx() { return owner.x + offX + owner.sway(); }
    public double cy() { return owner.y + offY; }
}
