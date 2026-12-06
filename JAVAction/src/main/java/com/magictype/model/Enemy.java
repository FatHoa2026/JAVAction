package com.magictype.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Một kẻ địch đang bay xuống, cầm một hoặc nhiều quả bóng.
 */
public class Enemy {
    public double x, y, speed, vy, angle, phase;
    public boolean dead;
    public EnemyType type;
    public int variant;
    public final List<Balloon> balloons = new ArrayList<>();

    public double sway() { return dead ? 0 : Math.sin(phase) * 6; }

    public boolean allPopped() {
        for (Balloon b : balloons) if (!b.popped) return false;
        return true;
    }
}
