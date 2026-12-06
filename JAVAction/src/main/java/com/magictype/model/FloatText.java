package com.magictype.model;

import java.awt.Color;
import java.awt.Font;

/**
 * Chữ nổi lên rồi mờ dần (+điểm, tên chiêu, -1 mạng...).
 */
public class FloatText {
    public double x, y, life = 1.2;
    public final String text;
    public final Color color;
    public final Font font;

    public FloatText(double x, double y, String text, Color color, Font font) {
        this.x = x;
        this.y = y;
        this.text = text;
        this.color = color;
        this.font = font;
    }
}
