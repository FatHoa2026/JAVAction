package com.magictype.render.sprite;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Các bộ phận dùng chung cho hình vẽ kẻ địch (cánh tay giơ lên, đôi chân).
 */
public final class SpriteParts {
    private SpriteParts() { }

    public static void raisedArm(Graphics2D g, double x, double y, Color sleeve, Color skin) {
    	// vẽ tay phải chung các nhân vật
    	//BasicStroke là 1 class implements interf Stroke, nó sẽ chứa các thuộc tính của nét vẽ
    	//setStroke sẽ set kiểu nét vẽ từ param BS
        g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)); // 4f là float 4 (độ dày nét là 4px), nét đầu tròn và chỗ nối tròn
        g.setColor(sleeve); // chọn màu mực
        g.draw(new Line2D.Double(x + 10, y + 22, x + 7, y - 2)); //stroke và màu đã set đc dùng
        g.setColor(skin);
        g.fill(new Ellipse2D.Double(x + 3, y - 8, 8, 8)); // vẽ hình tròn (vì height = width = 8px) ở vtri cách gốc 3 phải và trên 8
        g.setStroke(new BasicStroke(1f)); // reset lại stroke
    }

    public static void legs(Graphics2D g, double x, double y, Color pants) {
        g.setColor(pants);
        g.fill(new Rectangle2D.Double(x - 9, y + 36, 7, 8)); // vẽ ống quần
        g.fill(new Rectangle2D.Double(x + 2, y + 36, 7, 8));
        g.setColor(new Color(235, 235, 235));
        g.fill(new RoundRectangle2D.Double(x - 10, y + 43, 9, 4, 3, 3)); // vẽ giày, chân
        g.fill(new RoundRectangle2D.Double(x + 1, y + 43, 9, 4, 3, 3));
    }
}
