package com.magictype.render;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import com.magictype.game.Game;
import com.magictype.model.Debris;

import static com.magictype.config.GameConfig.GROUND_Y;
import static com.magictype.config.GameConfig.H;
import static com.magictype.config.GameConfig.W;

/**
 * Vẽ bầu trời, mây, thư viện, mặt nước ngập, rác trôi và mưa.
 */
class BackgroundPainter {
    private final Game game;
    /** Ảnh nền thư viện (vẽ sẵn một lần). */
    private final BufferedImage cityLayer = LibraryPainter.buildLayer();

    BackgroundPainter(Game game) { this.game = game; }

    void drawBackground(Graphics2D g) {
        // Trời âm u
        g.setPaint(new GradientPaint(0, 0, new Color(138, 154, 172), 0, GROUND_Y, new Color(208, 217, 225)));
        g.fillRect(-10, -10, W + 20, GROUND_Y + 10);

        // Mây mưa
        for (double[] c : game.scenery.clouds) {
            double s = c[2];
            g.setColor(new Color(196, 204, 214, 200));
            g.fill(new Ellipse2D.Double(c[0], c[1], 130 * s, 40 * s));
            g.fill(new Ellipse2D.Double(c[0] + 30 * s, c[1] - 20 * s, 76 * s, 48 * s));
            g.fill(new Ellipse2D.Double(c[0] + 66 * s, c[1] - 8 * s, 84 * s, 40 * s));
        }

        g.drawImage(cityLayer, 0, 0, null);
    }

    private Path2D wavePath() {
        Path2D p = new Path2D.Double();
        p.moveTo(-10, H + 10);
        for (int x = -10; x <= W + 10; x += 8) {
            double y = GROUND_Y + Math.sin(x * 0.035 + game.time * 2.0) * 2.6 + Math.sin(x * 0.08 - game.time * 1.4) * 1.6;
            p.lineTo(x, y);
        }
        p.lineTo(W + 10, H + 10);
        p.closePath();
        return p;
    }

    void drawWaterBase(Graphics2D g) {
        Path2D wave = wavePath();
        g.setPaint(new GradientPaint(0, GROUND_Y, new Color(150, 112, 68), 0, H, new Color(88, 62, 36)));
        g.fill(wave);

        // Phản chiếu thư viện, gợn sóng
        Shape oldClip = g.getClip();
        Composite oldComp = g.getComposite();
        g.setClip(0, GROUND_Y, W, H - GROUND_Y);
        for (int y = 0; y < 110; y += 2) {
            int srcY = GROUND_Y - 1 - y;
            if (srcY < 1) break;
            float a = 0.30f * (1 - y / 110f);
            g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, a));
            int off = (int) Math.round(Math.sin(game.time * 1.6 + y * 0.12) * (1 + y * 0.022));
            g.drawImage(cityLayer, off, GROUND_Y + y, off + W, GROUND_Y + y + 2, 0, srcY - 1, W, srcY + 1, null);
        }
        g.setComposite(oldComp);

        // Ánh trời trên mặt nước
        g.setPaint(new GradientPaint(0, GROUND_Y, new Color(220, 200, 160, 90), 0, GROUND_Y + 60, new Color(220, 200, 160, 0)));
        g.fillRect(0, GROUND_Y, W, 60);

        // Vệt sáng trôi
        for (int i = 0; i < 14; i++) {
            double sx = ((i * 97 + game.time * 18 * (1 + (i % 3) * 0.3)) % (W + 120)) - 60;
            double sy = GROUND_Y + 12 + (i * 23) % 96;
            double sw = 40 + (i * 13) % 50;
            g.setColor(new Color(225, 205, 165, 70));
            g.fill(new Ellipse2D.Double(sx, sy, sw, 3));
        }
        g.setClip(oldClip);

        // Mép sóng sáng
        g.setColor(new Color(190, 154, 104, 200));
        g.setStroke(new BasicStroke(2f));
        Path2D edge = new Path2D.Double();
        for (int x = -10; x <= W + 10; x += 8) {
            double y = GROUND_Y + Math.sin(x * 0.035 + game.time * 2.0) * 2.6 + Math.sin(x * 0.08 - game.time * 1.4) * 1.6;
            if (x == -10) edge.moveTo(x, y); else edge.lineTo(x, y);
        }
        g.draw(edge);
        g.setStroke(new BasicStroke(1f));
    }

    /** Lớp nước đục phủ lên chân nhân vật + vòng sóng quanh người. */
    void drawWaterFront(Graphics2D g) {
        Shape oldClip = g.getClip();
        g.setClip(0, GROUND_Y - 8, W, 70);
        g.setColor(new Color(122, 90, 54, 170));
        g.fill(wavePath());
        g.setClip(oldClip);

        double cx = W / 2.0;
        g.setStroke(new BasicStroke(1.6f));
        for (int i = 0; i < 2; i++) {
            double ph = (game.time * 0.7 + i * 0.5) % 1.0;
            double rw = 24 + ph * 48, rh = 4 + ph * 9;
            g.setColor(new Color(235, 215, 175, (int) (160 * (1 - ph))));
            g.draw(new Ellipse2D.Double(cx - rw, GROUND_Y + 6 - rh / 2, rw * 2, rh));
        }
        g.setStroke(new BasicStroke(1f));
    }

    void drawDebris(Graphics2D g) {
        for (Debris d : game.scenery.debris) {
            double y = GROUND_Y + 16 + d.depth * 70 + Math.sin(game.time * 1.6 + d.phase) * 2;
            double s = 0.8 + d.depth * 0.6;
            AffineTransform old = g.getTransform();
            g.translate(d.x, y);
            g.scale(s, s);
            g.rotate(Math.sin(game.time * 1.2 + d.phase) * 0.12);
            switch (d.kind) {
                case 0: // túi nilon
                    g.setColor(new Color(245, 245, 245, 200));
                    g.fill(new Ellipse2D.Double(-12, -4, 24, 9));
                    g.setStroke(new BasicStroke(1.5f));
                    g.setColor(new Color(220, 220, 220, 220));
                    g.draw(new Arc2D.Double(-5, -10, 10, 12, 0, 180, Arc2D.OPEN));
                    break;
                case 1: // dép
                    g.setColor(new Color(60, 130, 205));
                    g.fill(new Ellipse2D.Double(-11, -3, 22, 8));
                    g.setStroke(new BasicStroke(2f));
                    g.setColor(new Color(30, 90, 160));
                    g.draw(new Arc2D.Double(-6, -8, 12, 10, 0, 180, Arc2D.OPEN));
                    break;
                case 2: // cốc trà sữa
                    g.setColor(new Color(236, 222, 196));
                    Path2D cup = new Path2D.Double();
                    cup.moveTo(-5, -12); cup.lineTo(5, -12); cup.lineTo(4, 2); cup.lineTo(-4, 2); cup.closePath();
                    g.fill(cup);
                    g.setColor(new Color(190, 140, 90));
                    g.fill(new Rectangle2D.Double(-4.6, -5, 9.2, 7));
                    g.setColor(Color.WHITE);
                    g.fill(new Rectangle2D.Double(-6, -14, 12, 3));
                    g.setStroke(new BasicStroke(2f));
                    g.setColor(new Color(210, 50, 60));
                    g.draw(new Line2D.Double(1, -14, 4, -22));
                    break;
                case 3: // tờ giấy thi
                    g.setColor(new Color(250, 250, 250));
                    g.fill(new Rectangle2D.Double(-9, -6, 18, 11));
                    g.setColor(new Color(210, 50, 50));
                    g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 10));
                    g.drawString("F", -3, 4);
                    break;
                default: // lá cây
                    g.setColor(new Color(86, 128, 70));
                    g.fill(new Ellipse2D.Double(-9, -3, 18, 7));
                    g.setStroke(new BasicStroke(1f));
                    g.setColor(new Color(60, 96, 50));
                    g.draw(new Line2D.Double(-8, 0.5, 8, 0.5));
                    break;
            }
            g.setStroke(new BasicStroke(1f));
            g.setTransform(old);
        }
    }

    void drawRain(Graphics2D g) {
        g.setColor(new Color(230, 240, 250, 70));
        g.setStroke(new BasicStroke(1f));
        for (double[] d : game.scenery.rain) {
            g.draw(new Line2D.Double(d[0], d[1], d[0] - 2.2, d[1] + 16));
        }
    }
}
