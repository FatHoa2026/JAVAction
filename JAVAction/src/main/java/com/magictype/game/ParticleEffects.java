package com.magictype.game;

import java.awt.Color;

import com.magictype.model.Particle;

/**
 * Tạo các hạt hiệu ứng: nổ bóng, nước bắn, tia lửa lọ phép.
 */
public class ParticleEffects {
    private final Game game;

    public ParticleEffects(Game game) { this.game = game; }

    public void burst(double x, double y, Color color, int n) {
        for (int i = 0; i < n; i++) {
            Particle p = new Particle();
            double a = game.rnd.nextDouble() * Math.PI * 2;
            double s = 80 + game.rnd.nextDouble() * 200;
            p.x = x; p.y = y;
            p.vx = Math.cos(a) * s;
            p.vy = Math.sin(a) * s - 60;
            p.maxLife = p.life = 0.5 + game.rnd.nextDouble() * 0.5;
            p.size = 3 + game.rnd.nextDouble() * 4;
            p.color = game.rnd.nextBoolean() ? color : Color.WHITE;
            game.particles.add(p);
        }
    }

    /** Nước bắn tung tóe (nâu đục) khi có gì đó rơi xuống. */
    public void splash(double x, double y, int n) {
        Color[] cols = { new Color(150, 112, 66), new Color(196, 168, 120), new Color(235, 225, 205) };
        for (int i = 0; i < n; i++) {
            Particle p = new Particle();
            double a = -Math.PI * (0.15 + game.rnd.nextDouble() * 0.7);
            double s = 90 + game.rnd.nextDouble() * 190;
            p.x = x + (game.rnd.nextDouble() - 0.5) * 24;
            p.y = y;
            p.vx = Math.cos(a) * s;
            p.vy = Math.sin(a) * s;
            p.maxLife = p.life = 0.5 + game.rnd.nextDouble() * 0.5;
            p.size = 3 + game.rnd.nextDouble() * 4;
            p.color = cols[game.rnd.nextInt(cols.length)];
            p.splash = true;
            game.particles.add(p);
        }
    }

    public void spark(double x, double y, Color color) {
        Particle p = new Particle();
        p.x = x + (game.rnd.nextDouble() - 0.5) * 16;
        p.y = y;
        p.vx = (game.rnd.nextDouble() - 0.5) * 30;
        p.vy = -10 + game.rnd.nextDouble() * 20;
        p.maxLife = p.life = 0.4 + game.rnd.nextDouble() * 0.3;
        p.size = 2 + game.rnd.nextDouble() * 3;
        p.color = game.rnd.nextBoolean() ? color : Color.WHITE;
        game.particles.add(p);
    }
}
