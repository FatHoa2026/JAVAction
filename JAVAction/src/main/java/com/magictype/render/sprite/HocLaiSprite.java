package com.magictype.render.sprite;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Hình vẽ kẻ địch HỌC LẠI.
 */
public final class HocLaiSprite {
    private HocLaiSprite() { }

    /** Sinh viên HỌC LẠI: mặt xanh xao, quầng thâm mắt, cầm bài thi điểm F. */
    public static void draw(Graphics2D g, double x, double y, int v) {
        Color[] shirts = { new Color(160, 176, 190), new Color(190, 170, 150), new Color(150, 172, 150) };
        Color shirt = shirts[v % 3];
        Color skin = new Color(212, 222, 194);

        SpriteParts.legs(g, x, y, new Color(60, 68, 92));
        g.setColor(shirt);
        g.fill(new RoundRectangle2D.Double(x - 12, y + 18, 24, 21, 8, 8));

        // tay trái cầm bài thi F
        g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(shirt.darker()); // darker ver of current color
        g.draw(new Line2D.Double(x - 11, y + 22, x - 16, y + 34));
        g.setStroke(new BasicStroke(1f));
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(x - 20, y + 32, 7, 7));
        AffineTransform old = g.getTransform(); // Obj AT này để lưu những settings hiện tại của Obj g
        g.rotate(Math.toRadians(-12), x - 22, y + 34); // quay 12 radian quanh điểm ...
        g.setColor(Color.WHITE);
        g.fill(new Rectangle2D.Double(x - 31, y + 20, 15, 19)); // tờ giấy trắng
        g.setColor(new Color(205, 50, 50));
        g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        g.drawString("F", (float) (x - 27), (float) (y + 35)); // x là mép trái và y là mép dưới của string dc vẽ
        // phải ép sang float vì ko nhận param float
        g.setTransform(old); //lấy lại trg thái trc khi rotate

        SpriteParts.raisedArm(g, x, y, shirt.darker(), skin);

        // đầu
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(x - 11, y, 22, 22));
        g.setColor(new Color(50, 44, 48));
        Path2D hair = new Path2D.Double(); // Path2D vẽ đg thẳng bằng 2 điểm
        hair.moveTo(x - 11, y + 9); hair.lineTo(x - 12, y + 1); hair.lineTo(x - 6, y + 4); //moveTo là điểm bắt đầu
        hair.lineTo(x - 4, y - 3); hair.lineTo(x, y + 3); hair.lineTo(x + 4, y - 3);	// lineTo là điểm nối kết thúc
        hair.lineTo(x + 6, y + 4); hair.lineTo(x + 12, y + 1); hair.lineTo(x + 11, y + 9);
        hair.closePath(); // nối điểm đầu và cuối thành đg thg
        g.fill(hair);
        // mắt lờ đờ + quầng thâm
        g.setColor(Color.WHITE);
        g.fill(new Ellipse2D.Double(x - 7.5, y + 10, 5.5, 4.5));
        g.fill(new Ellipse2D.Double(x + 2, y + 10, 5.5, 4.5));
        g.setColor(new Color(30, 30, 40));
        g.fill(new Ellipse2D.Double(x - 5.8, y + 11.5, 2.4, 2.6));
        g.fill(new Ellipse2D.Double(x + 3.8, y + 11.5, 2.4, 2.6));
        g.setStroke(new BasicStroke(1.6f));
        g.draw(new Line2D.Double(x - 8, y + 10, x - 2, y + 10));
        g.draw(new Line2D.Double(x + 2, y + 10, x + 8, y + 10));
        g.setColor(new Color(120, 100, 150, 160));
        g.draw(new Arc2D.Double(x - 7.5, y + 12, 5.5, 4, 200, 140, Arc2D.OPEN));
        g.draw(new Arc2D.Double(x + 2, y + 12, 5.5, 4, 200, 140, Arc2D.OPEN));
        // miệng buồn
        g.setColor(new Color(90, 50, 50));
        g.draw(new Arc2D.Double(x - 4, y + 16, 8, 5, 20, 140, Arc2D.OPEN));
        g.setStroke(new BasicStroke(1f));
        // giọt mồ hôi
        g.setColor(new Color(120, 180, 235));
        g.fill(new Ellipse2D.Double(x + 11, y + 4, 4, 6));
    }
}
