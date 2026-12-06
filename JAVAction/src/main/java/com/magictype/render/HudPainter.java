package com.magictype.render;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;

import com.magictype.config.Fonts;
import com.magictype.data.SpellBook;
import com.magictype.game.Game;
import com.magictype.model.SpellType;

import static com.magictype.config.GameConfig.H;
import static com.magictype.config.GameConfig.MAX_LIVES;
import static com.magictype.config.GameConfig.W;

/**
 * Vẽ thanh trạng thái: điểm, học kỳ, combo, mạng, chiêu đang có hiệu lực, bảng "vừa học".
 */
class HudPainter {
    private final Game game;

    HudPainter(Game game) { this.game = game; }

    void drawHUD(Graphics2D g) {
        g.setColor(new Color(40, 20, 24, 150));
        g.fillRect(-10, -10, W + 20, 50);
        g.setColor(new Color(190, 40, 48));
        g.fillRect(-10, 38, W + 20, 3);
        g.setFont(Fonts.UI);
        g.setColor(Color.WHITE);
        g.drawString("Điểm: " + game.score, 16, 27);
        g.drawString("Học kỳ " + game.level, 190, 27);
        g.setColor(game.combo >= 5 ? new Color(255, 225, 80) : Color.WHITE);
        g.drawString("Combo " + game.combo + "  (x" + (1 + game.combo / 5) + ")", 330, 27);
        g.setColor(new Color(200, 220, 255));
        g.drawString("Kỷ lục: " + Math.max(game.highScore, game.score), 560, 27);

        for (int i = 0; i < MAX_LIVES; i++) {
            drawHeart(g, W - 40 - i * 36, 10, i < game.lives ? new Color(235, 60, 70) : new Color(90, 90, 100));
        }
    }

    /** Hiển thị các chiêu đang có hiệu lực dưới thanh HUD. */
    void drawEffects(Graphics2D g) {
        int x = 16, y = 48;

        if (game.boostTimer > 0)  x = chip(g, x, y, "hocbong x2  " + (int) Math.ceil(game.boostTimer) + "s", SpellBook.of(SpellType.DOUBLE_SCORE).color);
    }

    private int chip(Graphics2D g, int x, int y, String text, Color c) {
        g.setFont(Fonts.WORD);
        FontMetrics fm = g.getFontMetrics();
        int w = fm.stringWidth(text) + 22;
        g.setColor(new Color(20, 20, 45, 200));
        g.fill(new RoundRectangle2D.Double(x, y, w, 26, 14, 14));
        g.setStroke(new BasicStroke(2f));
        g.setColor(c);
        g.draw(new RoundRectangle2D.Double(x, y, w, 26, 14, 14));
        g.setStroke(new BasicStroke(1f));
        g.setColor(Color.WHITE);
        g.drawString(text, x + 11, y + 18);
        return x + w + 8;
    }

    private void drawHeart(Graphics2D g, double x, double y, Color c) {
        g.setColor(c);
        g.fill(new Ellipse2D.Double(x, y, 14, 14));
        g.fill(new Ellipse2D.Double(x + 11, y, 14, 14));
        Path2D p = new Path2D.Double();
        p.moveTo(x + 1, y + 10);
        p.lineTo(x + 24, y + 10);
        p.lineTo(x + 12.5, y + 23);
        p.closePath();
        g.fill(p);
    }

    void drawLearnedPanel(Graphics2D g) {
        if (game.lastLearned == null || game.learnedTimer <= 0) return;
        float a = (float) Math.min(1, game.learnedTimer);
        int bx = 20, by = H - 62, bw = W - 40, bh = 46;

        g.setColor(new Color(20, 20, 40, (int) (200 * a)));
        g.fill(new RoundRectangle2D.Double(bx, by, bw, bh, 16, 16));

        g.setFont(Fonts.SMALL);
        g.setColor(new Color(200, 200, 220, (int) (255 * a)));
        String label = game.lastLearned.tier == 0 ? "Phương thức chiêu:  " : "Vừa học:  ";
        g.drawString(label, bx + 16, by + 29);
        int x = bx + 16 + g.getFontMetrics().stringWidth(label);

        g.setFont(Fonts.WORD);
        g.setColor(new Color(255, 225, 80, (int) (255 * a)));
        g.drawString(game.lastLearned.text, x, by + 29);
        x += g.getFontMetrics().stringWidth(game.lastLearned.text);

        g.setFont(Fonts.SMALL);
        g.setColor(new Color(255, 255, 255, (int) (255 * a)));
        g.drawString("  —  " + game.lastLearned.meaning, x, by + 29);
    }
}
