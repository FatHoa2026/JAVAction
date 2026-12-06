package com.magictype.model;

/**
 * Tia phép bắn từ máy tính tới mục tiêu.
 */
public class Bolt {
    public final double x1, y1, x2, y2;
    public double life = 0.18;

    public Bolt(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }
}
