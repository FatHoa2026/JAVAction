package com.magictype.render;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;

import com.magictype.config.Fonts;
import com.magictype.game.Game;
import com.magictype.model.Potion;

/**
 * Vẽ bong bóng chiêu thức bay ngang trời (biểu tượng + chuỗi cần gõ + tên chiêu).
 */
class PotionPainter {
    private final Game game;

    PotionPainter(Game game) { this.game = game; }

    void drawPotion(Graphics2D g, Potion p) {
        double x = p.x, y = p.y;
        Color c = p.spell.color;

        // Quầng sáng
        float pulse = (float) (0.5 + 0.5 * Math.sin(game.time * 6));
        int glow = p.typed > 0 ? (int) (120 + 80 * pulse) : (int) (50 + 30 * pulse);
        g.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), glow));
        g.fill(new Ellipse2D.Double(x - 42, y - 42, 84, 84));

        // Bong bóng
        g.setColor(new Color(255, 255, 255, 225));
        g.fill(new Ellipse2D.Double(x - 31, y - 31, 62, 62));
        g.setColor(new Color(c.getRed(), c.getGreen(), c.getBlue(), 90));
        g.fill(new Ellipse2D.Double(x - 27, y - 27, 54, 54));
        g.setStroke(new BasicStroke(3f));
        g.setColor(c);
        g.draw(new Ellipse2D.Double(x - 31, y - 31, 62, 62));
        g.setStroke(new BasicStroke(1f));

        SpellIcons.draw(g, p.spell.type, x, y);

        g.setColor(new Color(255, 255, 255, 140));
        g.fill(new Ellipse2D.Double(x - 22, y - 25, 14, 8));

        // Nhãn chuỗi cần gõ
        g.setFont(Fonts.WORD);
        FontMetrics fm = g.getFontMetrics();
        String t = p.spell.text;
        double lw = fm.stringWidth(t) + 24, lh = 28, lx = x - lw / 2, ly = y + 36;
        g.setColor(new Color(20, 20, 45, 230));
        g.fill(new RoundRectangle2D.Double(lx, ly, lw, lh, 14, 14));
        g.setStroke(new BasicStroke(2f));
        g.setColor(c);
        g.draw(new RoundRectangle2D.Double(lx, ly, lw, lh, 14, 14));
        g.setStroke(new BasicStroke(1f));

        String done = t.substring(0, p.typed);
        String rest = t.substring(p.typed);
        float tx = (float) (x - fm.stringWidth(t) / 2.0);
        float ty = (float) (ly + 19);
        g.setColor(new Color(255, 232, 70));
        g.drawString(done, tx, ty);
        g.setColor(Color.WHITE);
        g.drawString(rest, tx + fm.stringWidth(done), ty);

        // Tên tiếng Việt của chiêu
        g.setFont(Fonts.NAME);
        fm = g.getFontMetrics();
        String nm = p.spell.name;
        float nx = (float) (x - fm.stringWidth(nm) / 2.0);
        float ny = (float) (ly + lh + 16);
        g.setColor(new Color(0, 0, 0, 180));
        g.drawString(nm, nx + 1, ny + 1);
        g.setColor(Color.WHITE);
        g.drawString(nm, nx, ny);
    }
}
