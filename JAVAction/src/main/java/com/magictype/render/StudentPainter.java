package com.magictype.render;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

import com.magictype.game.Game;

import static com.magictype.config.GameConfig.GROUND_Y;
import static com.magictype.config.GameConfig.W;
import static com.magictype.config.GameConfig.staffX;
import static com.magictype.config.GameConfig.staffY;

/**
 * Vẽ sinh viên Bách Khoa cầm máy tính bỏ túi (biểu cảm đổi theo tình huống).
 */
class StudentPainter {
    private final Game game;

    StudentPainter(Game game) { this.game = game; }

    void drawStudent(Graphics2D g) {
        double cx = W / 2.0, by = GROUND_Y + 22;   // by = vị trí bàn chân (chìm dưới nước)
        boolean casting = game.shockTimer > 0 || !game.bolts.isEmpty();
        boolean hurt = game.shakeTimer > 0;
        Color skin = new Color(246, 212, 180);
        Color jacket = new Color(190, 40, 48);
        Color jeans = new Color(52, 74, 120);
        Color bag = new Color(46, 78, 150);

        // balo
        g.setColor(bag);
        g.fill(new RoundRectangle2D.Double(cx - 27, by - 84, 17, 36, 7, 7));
        g.setColor(bag.darker());
        g.fill(new RoundRectangle2D.Double(cx - 25, by - 64, 13, 12, 4, 4));

        // chân (quần jeans)
        g.setColor(jeans);
        g.fill(new Rectangle2D.Double(cx - 9, by - 42, 8, 42));
        g.fill(new Rectangle2D.Double(cx + 1, by - 42, 8, 42));

        // thân áo khoác đỏ
        g.setColor(jacket);
        g.fill(new RoundRectangle2D.Double(cx - 13, by - 78, 26, 40, 10, 10));
        g.setColor(new Color(235, 235, 235));
        g.fill(new Rectangle2D.Double(cx - 1, by - 76, 2, 36));
        g.setColor(jacket.darker());
        g.fill(new Rectangle2D.Double(cx - 13, by - 44, 26, 6));

        // dây đeo balo
        g.setStroke(new BasicStroke(3f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(bag);
        g.draw(new Line2D.Double(cx - 9, by - 77, cx - 8, by - 46));

        // thẻ sinh viên đeo cổ
        g.setStroke(new BasicStroke(1f));
        g.setColor(new Color(255, 255, 255, 230));
        g.draw(new Line2D.Double(cx + 3, by - 77, cx + 3.5, by - 63));
        g.setColor(Color.WHITE);
        g.fill(new Rectangle2D.Double(cx - 0.5, by - 63, 8, 11));
        g.setColor(new Color(40, 90, 180));
        g.fill(new Rectangle2D.Double(cx - 0.5, by - 63, 8, 3));

        // tay trái buông
        g.setStroke(new BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(jacket);
        g.draw(new Line2D.Double(cx - 12, by - 72, cx - 17, by - 52));
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(cx - 21, by - 52, 8, 8));

        // tay phải giơ máy tính
        double handX = staffX() - 4, handY = staffY() + 16;
        g.setColor(jacket);
        g.draw(new Line2D.Double(cx + 11, by - 72, handX, handY));
        g.setStroke(new BasicStroke(1f));
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(handX - 4.5, handY - 4.5, 9, 9));

        // đầu
        double hx = cx, hy = by - 92;
        g.setColor(new Color(26, 22, 28));
        g.fill(new Ellipse2D.Double(hx - 14, hy - 17, 28, 24));
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(hx - 11.5, hy - 10, 23, 24));
        // tóc mái
        g.setColor(new Color(26, 22, 28));
        Path2D fringe = new Path2D.Double();
        fringe.moveTo(hx - 13, hy - 4);
        fringe.lineTo(hx - 9, hy - 15);
        fringe.lineTo(hx - 4, hy - 7);
        fringe.lineTo(hx + 1, hy - 16);
        fringe.lineTo(hx + 6, hy - 7);
        fringe.lineTo(hx + 12, hy - 14);
        fringe.lineTo(hx + 13, hy - 4);
        fringe.lineTo(hx + 8, hy - 6);
        fringe.lineTo(hx - 8, hy - 6);
        fringe.closePath();
        g.fill(fringe);
        // kính cận
        g.setStroke(new BasicStroke(1.8f));
        g.setColor(new Color(40, 40, 50));
        g.draw(new Ellipse2D.Double(hx - 10.5, hy - 3.5, 9, 9));
        g.draw(new Ellipse2D.Double(hx + 1.5, hy - 3.5, 9, 9));
        g.draw(new Line2D.Double(hx - 1.5, hy + 0.5, hx + 1.5, hy + 0.5));
        g.setColor(new Color(255, 255, 255, 70));
        g.fill(new Ellipse2D.Double(hx - 10, hy - 3, 8, 8));
        g.fill(new Ellipse2D.Double(hx + 2, hy - 3, 8, 8));
        g.setColor(new Color(30, 30, 40));
        g.fill(new Ellipse2D.Double(hx - 7, hy - 0.5, 3, 3.4));
        g.fill(new Ellipse2D.Double(hx + 4, hy - 0.5, 3, 3.4));
        // lông mày + miệng theo trạng thái
        g.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        if (hurt) {
            g.draw(new Line2D.Double(hx - 10, hy - 6, hx - 3, hy - 8));
            g.draw(new Line2D.Double(hx + 3, hy - 8, hx + 10, hy - 6));
            g.setColor(new Color(150, 60, 60));
            g.draw(new Arc2D.Double(hx - 3.5, hy + 7, 7, 5, 20, 140, Arc2D.OPEN));
            g.setColor(new Color(120, 180, 235));
            g.fill(new Ellipse2D.Double(hx + 11, hy - 8, 4, 6));
        } else if (casting) {
            g.draw(new Line2D.Double(hx - 10, hy - 7, hx - 3, hy - 7));
            g.draw(new Line2D.Double(hx + 3, hy - 7, hx + 10, hy - 7));
            g.setColor(new Color(130, 50, 60));
            g.fill(new Ellipse2D.Double(hx - 3, hy + 6.5, 6, 5));
        } else {
            boolean focus = game.anyProgress();
            g.draw(new Line2D.Double(hx - 10, hy - (focus ? 5.5 : 6.5), hx - 3, hy - (focus ? 7.5 : 6.5)));
            g.draw(new Line2D.Double(hx + 3, hy - (focus ? 7.5 : 6.5), hx + 10, hy - (focus ? 5.5 : 6.5)));
            g.setColor(new Color(160, 70, 70));
            g.draw(new Arc2D.Double(hx - 4, hy + 5, 8, 6, 200, 140, Arc2D.OPEN));
        }
        g.setStroke(new BasicStroke(1f));

        // máy tính bỏ túi = "cây gậy phép"
        double sx = staffX(), sy = staffY();
        double pulse = 0.5 + 0.5 * Math.sin(game.time * 6);
        int glowAlpha = (int) ((game.anyProgress() ? 150 : 70) + 60 * pulse);
        g.setColor(new Color(120, 220, 255, Math.min(255, glowAlpha)));
        g.fill(new Ellipse2D.Double(sx - 22, sy - 24, 44, 48));
        AffineTransform old = g.getTransform();
        g.rotate(Math.toRadians(-10), sx, sy);
        g.setColor(new Color(38, 42, 50));
        g.fill(new RoundRectangle2D.Double(sx - 10, sy - 16, 20, 32, 5, 5));
        g.setColor(game.anyProgress() ? new Color(200, 255, 220) : new Color(160, 215, 180));
        g.fill(new Rectangle2D.Double(sx - 7.5, sy - 13, 15, 8));
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 3; c++) {
                g.setColor(r == 0 && c == 2 ? new Color(235, 140, 60) : new Color(200, 205, 215));
                g.fill(new RoundRectangle2D.Double(sx - 7.5 + c * 5.4, sy - 2 + r * 4.6, 4.2, 3.4, 1.5, 1.5));
            }
        }
        g.setTransform(old);
    }
}
