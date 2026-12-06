package com.magictype.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.magictype.model.Debris;

import static com.magictype.config.GameConfig.GROUND_Y;
import static com.magictype.config.GameConfig.W;

/**
 * Cảnh nền chuyển động: mây, mưa, rác trôi. Không ảnh hưởng luật chơi.
 */
public class Scenery {
    public final double[][] clouds = new double[7][3];
    public final double[][] rain = new double[70][3];
    public final List<Debris> debris = new ArrayList<>();
    private final Random rnd;

    public Scenery(Random rnd) {
        this.rnd = rnd;
        for (double[] c : clouds) {
            c[0] = rnd.nextDouble() * W;
            c[1] = 30 + rnd.nextDouble() * 200;
            c[2] = 0.7 + rnd.nextDouble() * 0.9;
        }
        for (double[] d : rain) {
            d[0] = rnd.nextDouble() * (W + 60);
            d[1] = rnd.nextDouble() * GROUND_Y;
            d[2] = 420 + rnd.nextDouble() * 220;
        }
        for (int i = 0; i < 9; i++) {
            Debris d = new Debris();
            d.kind = i % 5;
            d.x = rnd.nextDouble() * W;
            d.depth = rnd.nextDouble();
            d.speed = 14 + rnd.nextDouble() * 22;
            d.phase = rnd.nextDouble() * 6.28;
            debris.add(d);
        }
    }

    /** Mây trôi (chạy cả khi ở menu / tạm dừng). */
    public void updateClouds(double dt) {
        for (double[] c : clouds) {
            c[0] += 10 * c[2] * dt;
            if (c[0] > W + 120) c[0] = -160;
        }
    }

    /** Mưa rơi và rác trôi trên mặt nước. */
    public void updateRainAndDebris(double dt) {
        for (double[] d : rain) {
            d[1] += d[2] * dt;
            d[0] -= d[2] * 0.1 * dt;
            if (d[1] > GROUND_Y + 6) {
                d[1] = -20 - rnd.nextDouble() * 80;
                d[0] = rnd.nextDouble() * (W + 80);
            }
        }
        for (Debris d : debris) {
            d.x += d.speed * dt;
            if (d.x > W + 40) {
                d.x = -40;
                d.depth = rnd.nextDouble();
                d.kind = rnd.nextInt(5);
            }
        }
    }
}
