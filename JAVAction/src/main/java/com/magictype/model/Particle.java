package com.magictype.model;

import java.awt.Color;

/**
 * Một hạt hiệu ứng (tia lửa, nước bắn...).
 */
public class Particle {
    public double x, y, vx, vy, life, maxLife, size;
    public Color color;
    /** true nếu là nước bắn (biến mất khi rơi xuống mặt nước). */
    public boolean splash;
}
