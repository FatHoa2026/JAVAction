package com.magictype.render;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

import com.magictype.model.SpellType;

/**
 * Biểu tượng của từng chiêu (bài A+, trăng zZ, gái Alime, kính lúp, giấy khen ĐRL, mũ cử nhân).
 */
final class SpellIcons {
    private SpellIcons() { }

    private static Path2D star(double cx, double cy, double r) {
        Path2D p = new Path2D.Double();
        for (int i = 0; i < 10; i++) {
            double ang = -Math.PI / 2 + i * Math.PI / 5;
            double rr = (i % 2 == 0) ? r : r * 0.45;
            double px = cx + Math.cos(ang) * rr, py = cy + Math.sin(ang) * rr;
            if (i == 0) p.moveTo(px, py); else p.lineTo(px, py);
        }
        p.closePath();
        return p;
    }

    public static void draw(Graphics2D g, SpellType t, double cx, double cy) {
        AffineTransform old = g.getTransform();
        switch (t) {
            case CLEAR_ALL: { // bài thi điểm A+
                g.rotate(Math.toRadians(-8), cx, cy);
                g.setColor(Color.WHITE);
                g.fill(new RoundRectangle2D.Double(cx - 18, cy - 22, 36, 44, 4, 4));
                g.setStroke(new BasicStroke(1f));
                g.setColor(new Color(176, 196, 226));
                for (int i = 0; i < 4; i++) g.draw(new Line2D.Double(cx - 14, cy + 8 + i * 3.5, cx + 14, cy + 8 + i * 3.5));
                g.setColor(new Color(215, 40, 50));
                g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
                FontMetrics fm = g.getFontMetrics();
                g.drawString("A+", (float) (cx - fm.stringWidth("A+") / 2.0), (float) (cy + 2));
                g.setStroke(new BasicStroke(2f));
                g.draw(new Ellipse2D.Double(cx - 15, cy - 18, 30, 26));
                break;
            }
            
            case KILL_LOWEST: { // kính lúp phúc khảo
                g.setColor(new Color(190, 225, 245, 190));
                g.fill(new Ellipse2D.Double(cx - 17, cy - 19, 26, 26));
                g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.setColor(new Color(70, 76, 90));
                g.draw(new Ellipse2D.Double(cx - 17, cy - 19, 26, 26));
                g.setColor(new Color(130, 90, 55));
                g.setStroke(new BasicStroke(6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.draw(new Line2D.Double(cx + 6, cy + 4, cx + 18, cy + 17));
                g.setColor(new Color(40, 170, 90));
                g.setStroke(new BasicStroke(3.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                Path2D tick = new Path2D.Double();
                tick.moveTo(cx - 11, cy - 6); tick.lineTo(cx - 6, cy - 1); tick.lineTo(cx + 2, cy - 12);
                g.draw(tick);
                g.setStroke(new BasicStroke(1f));
                break;
            }
            case HEAL: { // giấy khen điểm rèn luyện
                g.rotate(Math.toRadians(6), cx, cy);
                g.setColor(new Color(255, 248, 222));
                g.fill(new RoundRectangle2D.Double(cx - 21, cy - 17, 42, 34, 4, 4));
                g.setStroke(new BasicStroke(2f));
                g.setColor(new Color(200, 55, 60));
                g.draw(new RoundRectangle2D.Double(cx - 21, cy - 17, 42, 34, 4, 4));
                g.setColor(new Color(245, 190, 40));
                g.fill(star(cx, cy - 5, 10));
                g.setStroke(new BasicStroke(1f));
                g.setColor(new Color(200, 55, 60));
                g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
                FontMetrics fm = g.getFontMetrics();
                g.drawString("ĐRL", (float) (cx - fm.stringWidth("ĐRL") / 2.0), (float) (cy + 13));
                break;
            }
            case DOUBLE_SCORE: { // mũ tốt nghiệp + đồng xu học bổng
                g.setColor(new Color(36, 38, 48));
                g.fill(new Ellipse2D.Double(cx - 10, cy - 4, 20, 14));
                Path2D board = new Path2D.Double();
                board.moveTo(cx - 20, cy - 6); board.lineTo(cx, cy - 16); board.lineTo(cx + 20, cy - 6); board.lineTo(cx, cy + 3);
                board.closePath();
                g.setColor(new Color(24, 26, 34));
                g.fill(board);
                g.setStroke(new BasicStroke(1.8f));
                g.setColor(new Color(240, 190, 50));
                g.draw(new Line2D.Double(cx + 16, cy - 6, cx + 16, cy + 8));
                g.fill(new Ellipse2D.Double(cx + 13.5, cy + 7, 5, 6));
                // đồng xu
                g.setColor(new Color(240, 190, 50));
                g.fill(new Ellipse2D.Double(cx - 18, cy + 4, 18, 18));
                g.setColor(new Color(200, 140, 20));
                g.setStroke(new BasicStroke(2f));
                g.draw(new Ellipse2D.Double(cx - 18, cy + 4, 18, 18));
                g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
                g.drawString("$", (float) (cx - 12.5), (float) (cy + 18));
                g.setStroke(new BasicStroke(1f));
                break;
            }
        }
        g.setTransform(old);
    }
}
