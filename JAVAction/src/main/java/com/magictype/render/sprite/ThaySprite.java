package com.magictype.render.sprite;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Hình vẽ kẻ địch THẦY KHÓ TÍNH.
 */
public final class ThaySprite {
    private ThaySprite() { }

    /** Thầy KHÓ TÍNH: tóc xoăn bồng, kính không gọng, vest đen, sơ mi trắng, cà vạt sọc, cầm thước kẻ đỏ. */
    public static void draw(Graphics2D g, double x, double y, int v) {
        Color[] ties = { new Color(24, 34, 84), new Color(92, 28, 40), new Color(22, 72, 62) };
        Color tie = ties[v % 3];
        Color skin = new Color(236, 200, 166);
        Color hairC = new Color(22, 18, 20);
        Color hairHi = new Color(78, 64, 62);
        Color suit = new Color(30, 30, 36);

        // chân + giày đen
        g.setColor(new Color(36, 36, 44));
        g.fill(new Rectangle2D.Double(x - 9, y + 36, 7, 8));
        g.fill(new Rectangle2D.Double(x + 2, y + 36, 7, 8));
        g.setColor(new Color(14, 14, 18));
        g.fill(new RoundRectangle2D.Double(x - 10, y + 43, 9, 4, 3, 3));
        g.fill(new RoundRectangle2D.Double(x + 1, y + 43, 9, 4, 3, 3));

        // thân: vest đen + sơ mi trắng + cà vạt sọc
        g.setColor(suit);
        g.fill(new RoundRectangle2D.Double(x - 12, y + 18, 24, 21, 8, 8));
        Path2D shirt = new Path2D.Double();
        shirt.moveTo(x - 5, y + 18.5);
        shirt.lineTo(x + 5, y + 18.5);
        shirt.lineTo(x, y + 32);
        shirt.closePath();
        g.setColor(new Color(247, 247, 247));
        g.fill(shirt);
        g.setStroke(new BasicStroke(1f));
        g.setColor(new Color(64, 64, 74));
        g.draw(new Line2D.Double(x - 5, y + 18.5, x - 1.5, y + 32));
        g.draw(new Line2D.Double(x + 5, y + 18.5, x + 1.5, y + 32));
        Path2D tiePath = new Path2D.Double();
        tiePath.moveTo(x - 1.8, y + 19.5);
        tiePath.lineTo(x + 1.8, y + 19.5);
        tiePath.lineTo(x + 2.8, y + 30);
        tiePath.lineTo(x, y + 36);
        tiePath.lineTo(x - 2.8, y + 30);
        tiePath.closePath();
        g.setColor(tie);
        g.fill(tiePath);
        Shape oldClip = g.getClip();
        g.clip(tiePath);
        g.setStroke(new BasicStroke(0.8f));
        g.setColor(new Color(218, 188, 100));
        for (int k = 0; k < 6; k++) g.draw(new Line2D.Double(x - 4, y + 21 + k * 3.4, x + 4, y + 17 + k * 3.4));
        g.setClip(oldClip);
        g.setStroke(new BasicStroke(1f));

        // tay trái cầm thước kẻ đỏ giơ lên
        g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(new Color(44, 44, 52));
        g.draw(new Line2D.Double(x - 11, y + 22, x - 17, y + 31));
        g.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(new Color(205, 45, 50));
        g.draw(new Line2D.Double(x - 18, y + 34, x - 25, y + 6));
        g.setStroke(new BasicStroke(1f));
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(x - 21, y + 29, 7, 7));

        SpriteParts.raisedArm(g, x, y, new Color(44, 44, 52), skin);

        // tóc xoăn bồng phía sau đầu
        double hx = x, hy = y + 10;
        double[][] back = {
                {-12, -2, 6.5}, {-13.5, 4, 6.5}, {-13.5, 10, 6.5}, {-12.5, 16, 6}, {-10, 21, 5},
                {12, -2, 6.5}, {13.5, 4, 6.5}, {13.5, 10, 6.5}, {12.5, 16, 6}, {10, 21, 5},
                {-8, -8, 6.5}, {-2, -11, 7}, {5, -10, 7}, {10, -6, 6.5}, {0, -3, 8}
        };
        for (double[] c : back) {
            g.setColor(hairC);
            g.fill(new Ellipse2D.Double(hx + c[0] - c[2], hy + c[1] - c[2], c[2] * 2, c[2] * 2));
        }
        g.setStroke(new BasicStroke(1f));
        g.setColor(hairHi);
        for (double[] c : back) {
            g.draw(new Arc2D.Double(hx + c[0] - c[2] + 2.2, hy + c[1] - c[2] + 2.2, c[2] * 2 - 4.4, c[2] * 2 - 4.4, 40, 190, Arc2D.OPEN));
        }

        // mặt
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(x - 10, y + 1, 20, 21));

        // tóc mái xoăn phủ trán
        double[][] fringe = { {-7.5, 1.5, 4.2}, {-2.5, -0.2, 4.4}, {3, 0, 4.5}, {7.8, 1.8, 4.2}, {-10, 5, 3.2}, {10, 5, 3.2} };
        for (double[] c : fringe) {
            g.setColor(hairC);
            g.fill(new Ellipse2D.Double(hx + c[0] - c[2], y + c[1] - c[2], c[2] * 2, c[2] * 2));
        }
        g.setColor(hairHi);
        for (double[] c : fringe) {
            g.draw(new Arc2D.Double(hx + c[0] - c[2] + 1.4, y + c[1] - c[2] + 1.4, c[2] * 2 - 2.8, c[2] * 2 - 2.8, 30, 180, Arc2D.OPEN));
        }

        // kính không gọng
        g.setColor(new Color(225, 238, 248, 90));
        g.fill(new Ellipse2D.Double(x - 8.8, y + 8, 7.4, 6.4));
        g.fill(new Ellipse2D.Double(x + 1.4, y + 8, 7.4, 6.4));
        g.setStroke(new BasicStroke(0.9f));
        g.setColor(new Color(210, 188, 112));
        g.draw(new Ellipse2D.Double(x - 8.8, y + 8, 7.4, 6.4));
        g.draw(new Ellipse2D.Double(x + 1.4, y + 8, 7.4, 6.4));
        g.draw(new Line2D.Double(x - 1.4, y + 10.6, x + 1.4, y + 10.6));
        g.draw(new Line2D.Double(x - 8.8, y + 10.6, x - 10.4, y + 10));
        g.draw(new Line2D.Double(x + 8.8, y + 10.6, x + 10.4, y + 10));
        g.setColor(new Color(26, 24, 30));
        g.fill(new Ellipse2D.Double(x - 6.2, y + 10, 2.3, 2.5));
        g.fill(new Ellipse2D.Double(x + 3.9, y + 10, 2.3, 2.5));

        // lông mày cau có + miệng nghiêm nghị
        g.setStroke(new BasicStroke(1.9f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(hairC);
        g.draw(new Line2D.Double(x - 9.5, y + 6.2, x - 2.5, y + 7.8));
        g.draw(new Line2D.Double(x + 2.5, y + 7.8, x + 9.5, y + 6.2));
        g.setStroke(new BasicStroke(1.3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(new Color(150, 82, 82));
        g.draw(new Line2D.Double(x - 3, y + 18.2, x + 3, y + 18.2));
        g.setColor(new Color(196, 150, 126));
        g.draw(new Line2D.Double(x, y + 12.6, x - 0.7, y + 15.2));
        g.setStroke(new BasicStroke(1f));
    }
}
