package com.magictype.render;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;

import com.magictype.game.Game;
import com.magictype.model.Bolt;
import com.magictype.model.FloatText;
import com.magictype.model.Particle;

import static com.magictype.config.GameConfig.staffX;
import static com.magictype.config.GameConfig.staffY;

/**
 * Vẽ tia phép, sóng chiêu thức, hạt hiệu ứng và chữ nổi.
 */
class EffectsPainter {
    private final Game game;

    EffectsPainter(Game game) { this.game = game; }

    void drawBolts(Graphics2D g) {
        for (Bolt b : game.bolts) {
            float a = (float) Math.max(0, b.life / 0.18);
            g.setStroke(new BasicStroke(8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(new Color(120, 220, 255, (int) (140 * a)));
            g.draw(new Line2D.Double(b.x1, b.y1, b.x2, b.y2));
            g.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(new Color(255, 255, 255, (int) (255 * a)));
            g.draw(new Line2D.Double(b.x1, b.y1, b.x2, b.y2));
        }
        g.setStroke(new BasicStroke(1f));
    }

    /** Vòng sóng phép lan ra từ máy tính khi dùng chiêu. */
    void drawShockwave(Graphics2D g) {
        if (game.shockTimer <= 0) return;
        double progress = 1 - game.shockTimer / 0.6;
        double r = progress * 950;
        int alpha = (int) (210 * (1 - progress));
        g.setStroke(new BasicStroke((float) (14 * (1 - progress) + 2)));
        g.setColor(new Color(game.shockColor.getRed(), game.shockColor.getGreen(), game.shockColor.getBlue(), Math.max(0, alpha)));
        g.draw(new Ellipse2D.Double(staffX() - r, staffY() - r, r * 2, r * 2));
        g.setStroke(new BasicStroke(1f));
    }

    void drawParticles(Graphics2D g) {
        for (Particle p : game.particles) {
            int a = (int) (255 * Math.max(0, p.life / p.maxLife));
            Color c = p.color;
            g.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), a));
            g.fill(new Ellipse2D.Double(p.x - p.size / 2, p.y - p.size / 2, p.size, p.size));
        }
    }

    void drawFloatTexts(Graphics2D g) {
        for (FloatText t : game.texts) {
            int a = (int) (255 * Math.min(1, Math.max(0, t.life)));
            g.setFont(t.font);
            FontMetrics fm = g.getFontMetrics();
            float x = (float) (t.x - fm.stringWidth(t.text) / 2.0);
            g.setColor(new Color(0, 0, 0, a / 2));
            g.drawString(t.text, x + 2, (float) t.y + 2);
            g.setColor(new Color(t.color.getRed(), t.color.getGreen(), t.color.getBlue(), a));
            g.drawString(t.text, x, (float) t.y);
        }
    }
}
