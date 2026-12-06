package com.magictype.render.sprite;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Hình vẽ kẻ địch NỢ MÔN.
 */
public final class NoMonSprite {
    private NoMonSprite() { }

    /** Sinh viên NỢ MÔN: trùm mũ hoodie, lo lắng, kéo theo quả tạ xiềng và cầm giấy nợ. */
    public static void draw(Graphics2D g, double x, double y, int v) {
        Color[] hoods = { new Color(150, 110, 80), new Color(110, 120, 142), new Color(134, 100, 112) };
        Color hood = hoods[v % 3];
        Color skin = new Color(238, 200, 166);

        SpriteParts.legs(g, x, y, new Color(70, 70, 80));
        // xiềng + tạ
        g.setColor(new Color(60, 60, 66));
        g.setStroke(new BasicStroke(1.5f));
        g.draw(new Line2D.Double(x - 6, y + 44, x - 16, y + 47));
        g.fill(new Ellipse2D.Double(x - 24, y + 42, 9, 9));
        g.setStroke(new BasicStroke(1f));

        g.setColor(hood);
        g.fill(new RoundRectangle2D.Double(x - 12, y + 18, 24, 21, 8, 8));
        g.setColor(hood.darker());
        g.fill(new RoundRectangle2D.Double(x - 7, y + 30, 14, 6, 3, 3));

        // tay trái cầm giấy nợ
        g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(hood.darker());
        g.draw(new Line2D.Double(x - 11, y + 22, x - 17, y + 34));
        g.setStroke(new BasicStroke(1f));
        g.setColor(Color.WHITE);
        g.fill(new Rectangle2D.Double(x - 32, y + 24, 14, 26));
        g.setColor(new Color(205, 50, 50));
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 9));
        g.drawString("NỢ", (float) (x - 30), (float) (y + 35));
        g.setColor(new Color(160, 160, 170));
        g.drawLine((int) (x - 30), (int) (y + 39), (int) (x - 21), (int) (y + 39));
        g.drawLine((int) (x - 30), (int) (y + 43), (int) (x - 21), (int) (y + 43));
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(x - 21, y + 31, 7, 7));

        SpriteParts.raisedArm(g, x, y, hood.darker(), skin);

        // mũ hoodie + mặt
        g.setColor(hood.darker());
        g.fill(new Ellipse2D.Double(x - 14, y - 3, 28, 26));
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(x - 9.5, y + 2, 19, 19));
        // mắt tròn lo lắng
        g.setColor(Color.WHITE);
        g.fill(new Ellipse2D.Double(x - 8, y + 8, 7, 7));
        g.fill(new Ellipse2D.Double(x + 1, y + 8, 7, 7));
        g.setColor(new Color(30, 30, 40));
        g.fill(new Ellipse2D.Double(x - 5.5, y + 10.5, 3, 3));
        g.fill(new Ellipse2D.Double(x + 3.5, y + 10.5, 3, 3));
        g.setStroke(new BasicStroke(1.5f));
        g.draw(new Line2D.Double(x - 8.5, y + 7.5, x - 3, y + 5.5));
        g.draw(new Line2D.Double(x + 3, y + 5.5, x + 8.5, y + 7.5));
        // miệng mếu
        Path2D mouth = new Path2D.Double();
        mouth.moveTo(x - 4, y + 17);
        mouth.lineTo(x - 2, y + 15.5);
        mouth.lineTo(x, y + 17);
        mouth.lineTo(x + 2, y + 15.5);
        mouth.lineTo(x + 4, y + 17);
        g.setColor(new Color(110, 55, 55));
        g.draw(mouth);
        g.setStroke(new BasicStroke(1f));
        g.setColor(new Color(120, 180, 235));
        g.fill(new Ellipse2D.Double(x + 9, y + 4, 4, 6));
    }
}
