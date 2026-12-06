package com.magictype.render;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.util.Random;

import static com.magictype.config.GameConfig.GROUND_Y;
import static com.magictype.config.GameConfig.W;

/**
 * Vẽ thư viện Tạ Quang Bửu (theo ảnh chụp thật) vào một ảnh nền, chỉ vẽ MỘT lần khi khởi động.
 */
public final class LibraryPainter {
    private LibraryPainter() { }

    // Thư viện được vẽ theo tọa độ của ảnh chụp thật (rộng ~1000, mặt đất ở y=700), rồi thu nhỏ vào game.
    /** Tỉ lệ thu nhỏ. */
    private static final double LS = 0.68;
    /** Dịch ngang: tâm tòa nhà (x=500) rơi vào giữa màn hình. */
    private static final double LOX = 140;
    /** Dịch dọc: mặt đất ảnh (y=700) trùng mặt nước. */
    private static final double LOY = GROUND_Y - 700 * LS;

    /** Tạo ảnh nền chứa tòa nhà thư viện. */
    public static BufferedImage buildLayer() {
        BufferedImage layer = new BufferedImage(W, GROUND_Y, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = layer.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.translate(LOX, LOY);
        g.scale(LS, LS);
        Random r = new Random(11);
        drawLibrary(g, r);
        g.dispose();
        return layer;
    }

    private static Color glassColor(Random r, boolean lit) {
        if (lit) return new Color(250, 226, 160);
        int d = r.nextInt(14);
        return new Color(150 + d, 152 + d, 164 + d);
    }

    /** Cửa sổ kính có khung trắng và thanh chia đứng. */
    private static void drawWindow(Graphics2D g, double x, double y, double w, double h, int mullions, Random r) {
        boolean lit = r.nextInt(9) == 0;
        g.setPaint(new GradientPaint(0, (float) y, glassColor(r, lit), 0, (float) (y + h), lit ? new Color(236, 200, 120) : new Color(112, 116, 132)));
        g.fill(new Rectangle2D.Double(x, y, w, h));
        g.setStroke(new BasicStroke(2.6f));
        g.setColor(new Color(246, 247, 249));
        g.draw(new Rectangle2D.Double(x, y, w, h));
        g.setStroke(new BasicStroke(1.6f));
        for (int m = 1; m <= mullions; m++) {
            double mx = x + w * m / (mullions + 1);
            g.draw(new Line2D.Double(mx, y, mx, y + h));
        }
        g.setStroke(new BasicStroke(1f));
    }

    private static void drawSideWing(Graphics2D g, double x0, double x1, boolean leftSide, Random r) {
        Color wall = new Color(238, 240, 243);
        g.setColor(wall);
        g.fill(new Rectangle2D.Double(x0, 300, x1 - x0, 410));
        // mái đua
        g.setColor(new Color(246, 247, 249));
        g.fill(new Rectangle2D.Double(x0, 272, x1 - x0, 18));
        g.setColor(new Color(206, 210, 217));
        g.fill(new Rectangle2D.Double(x0, 290, x1 - x0, 10));
        // mép giáp khối chính
        g.setColor(new Color(214, 218, 224));
        if (leftSide) g.fill(new Rectangle2D.Double(x1 - 5, 300, 5, 410));
        else g.fill(new Rectangle2D.Double(x0, 300, 5, 410));
        // cửa sổ
        for (int row = 0; row < 9; row++) {
            double wy = 332 + row * 43.5;
            for (int col = 0; col < 5; col++) {
                double wx = leftSide ? 25 - col * 92 : 892 + col * 92;
                if (wx + 75 > x1 && leftSide) continue;
                if (wx < x0 || wx + 75 > x1 + 90) continue;
                drawWindow(g, wx, wy, 75, 24, 2, r);
            }
        }
    }

    private static void drawColumn(Graphics2D g, double cx, double top, double bot, double w) {
        g.setPaint(new GradientPaint((float) (cx - w / 2), 0, new Color(250, 250, 252), (float) (cx + w / 2), 0, new Color(176, 180, 188)));
        g.fill(new Rectangle2D.Double(cx - w / 2, top, w, bot - top));
        g.setColor(new Color(255, 255, 255, 140));
        g.fill(new Rectangle2D.Double(cx - w / 2 + 2, top, w * 0.22, bot - top));
    }

    private static void drawCanopyBlock(Graphics2D g, double x, double w, boolean withSign) {
        Color blue = new Color(46, 62, 168);
        // dải xanh
        g.setColor(blue);
        g.fill(new Rectangle2D.Double(x, 467, w, 14));
        g.setColor(new Color(120, 136, 220));
        g.fill(new Rectangle2D.Double(x, 467, w, 3));
        // khối trắng
        g.setColor(new Color(244, 245, 248));
        g.fill(new Rectangle2D.Double(x, 481, w, 25));
        // lam che nắng ngang
        g.setColor(new Color(92, 96, 106));
        g.fill(new Rectangle2D.Double(x, 506, w, 88));
        g.setStroke(new BasicStroke(3f));
        for (double yy = 509; yy < 592; yy += 6) {
            g.setColor(new Color(232, 234, 238));
            g.draw(new Line2D.Double(x, yy, x + w, yy));
        }
        g.setStroke(new BasicStroke(1.4f));
        g.setColor(new Color(70, 74, 84));
        for (double xx = x + 38; xx < x + w; xx += 38) g.draw(new Line2D.Double(xx, 506, xx, 594));
        g.setStroke(new BasicStroke(1f));
        g.setColor(new Color(224, 227, 232));
        g.fill(new Rectangle2D.Double(x, 592, w, 8));

        if (withSign) {
            g.setColor(new Color(196, 148, 52));
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 9));
            FontMetrics fm = g.getFontMetrics();
            String t1 = "THƯ VIỆN";
            g.drawString(t1, (float) (x + (w - fm.stringWidth(t1)) / 2), (float) 492);
            g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 17));
            fm = g.getFontMetrics();
            String t2 = "TẠ QUANG BỬU";
            g.drawString(t2, (float) (x + (w - fm.stringWidth(t2)) / 2), (float) 504);
        }
    }

    private static void drawClock(Graphics2D g, double cx, double cy, double rad) {
        g.setColor(new Color(150, 154, 162));
        g.fill(new Ellipse2D.Double(cx - rad - 3, cy - rad - 3, (rad + 3) * 2, (rad + 3) * 2));
        g.setColor(new Color(252, 252, 250));
        g.fill(new Ellipse2D.Double(cx - rad, cy - rad, rad * 2, rad * 2));
        g.setColor(new Color(40, 40, 46));
        for (int i = 0; i < 12; i++) {
            double a = Math.toRadians(i * 30 - 90);
            double r1 = rad - 3, r2 = rad - (i % 3 == 0 ? 10 : 6);
            g.setStroke(new BasicStroke(i % 3 == 0 ? 2.4f : 1.4f));
            g.draw(new Line2D.Double(cx + Math.cos(a) * r1, cy + Math.sin(a) * r1, cx + Math.cos(a) * r2, cy + Math.sin(a) * r2));
        }
        // 10:10
        g.setStroke(new BasicStroke(3.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        double ha = Math.toRadians(-60 - 90 + 0), ma = Math.toRadians(60 - 90);
        g.draw(new Line2D.Double(cx, cy, cx + Math.cos(ha) * rad * 0.5, cy + Math.sin(ha) * rad * 0.5));
        g.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(new Line2D.Double(cx, cy, cx + Math.cos(ma) * rad * 0.78, cy + Math.sin(ma) * rad * 0.78));
        g.setStroke(new BasicStroke(1f));
        g.fill(new Ellipse2D.Double(cx - 2.5, cy - 2.5, 5, 5));
    }

    private static void drawLibrary(Graphics2D g, Random r) {
        Color wall = new Color(236, 238, 241);
        Color shade = new Color(214, 218, 224);
        Color blue = new Color(46, 62, 168);

        // Cánh nhà hai bên (kéo dài ra ngoài màn hình)
        drawSideWing(g, -230, 105, true, r);
        drawSideWing(g, 878, 1230, false, r);

        // Khối chính + hai trụ bên
        g.setColor(wall);
        g.fill(new Rectangle2D.Double(105, 62, 773, 580));
        g.setColor(shade);
        g.fill(new Rectangle2D.Double(105, 62, 40, 580));
        g.fill(new Rectangle2D.Double(830, 62, 48, 580));
        g.setColor(new Color(224, 227, 232));
        g.fill(new Rectangle2D.Double(145, 108, 685, 98));

        // Ăng-ten trên mái
        g.setStroke(new BasicStroke(2f));
        g.setColor(new Color(138, 142, 150));
        double[] ax = { 112, 205, 258 };
        for (double x : ax) {
            g.draw(new Line2D.Double(x, 62, x, 18));
            g.setColor(new Color(220, 222, 228));
            g.fill(new Rectangle2D.Double(x - 4, 18, 8, 22));
            g.setColor(new Color(138, 142, 150));
            g.draw(new Rectangle2D.Double(x - 4, 18, 8, 22));
        }
        g.setStroke(new BasicStroke(1f));

        // Mái cong viền xanh
        g.setColor(new Color(206, 210, 218));
        g.fill(new RoundRectangle2D.Double(140, 94, 694, 22, 24, 24));
        g.setColor(blue);
        g.fill(new RoundRectangle2D.Double(140, 88, 694, 16, 22, 22));
        g.setColor(new Color(120, 136, 220));
        g.fill(new Rectangle2D.Double(160, 90, 654, 3));

        // Hốc tầng trên cùng với hàng cột tròn
        g.setPaint(new GradientPaint(0, 112, new Color(110, 114, 122), 0, 210, new Color(172, 176, 184)));
        g.fill(new Rectangle2D.Double(253, 112, 470, 98));
        g.setColor(new Color(86, 94, 112));
        g.fill(new Rectangle2D.Double(262, 138, 452, 62));
        g.setStroke(new BasicStroke(1.4f));
        g.setColor(new Color(214, 218, 226));
        for (double x = 262; x <= 714; x += 28.3) g.draw(new Line2D.Double(x, 138, x, 200));
        g.draw(new Line2D.Double(262, 168, 714, 168));
        g.setStroke(new BasicStroke(1f));
        double[] colX = { 308, 369, 430, 490, 548, 607, 666 };
        for (double cx : colX) drawColumn(g, cx, 122, 207, 16);
        g.setColor(new Color(246, 247, 249));
        g.fill(new Rectangle2D.Double(253, 203, 470, 9));

        // Lưới cửa sổ 4 tầng
        double[][] cols = { {253, 300}, {308, 360}, {371, 425}, {433, 541}, {549, 601}, {615, 668}, {674, 720} };
        for (int row = 0; row < 4; row++) {
            double wy = 237 + row * 55.5;
            for (double[] c : cols) {
                int mul = (c[1] - c[0] > 80) ? 5 : 2;
                drawWindow(g, c[0], wy, c[1] - c[0], 33, mul, r);
            }
            g.setColor(new Color(204, 208, 215));
            g.fill(new Rectangle2D.Double(145, wy + 38, 685, 3));
        }

        // Hai khối mái che viền xanh + chính giữa là đồng hồ
        g.setColor(new Color(228, 231, 236));
        g.fill(new Rectangle2D.Double(440, 462, 90, 138));
        drawCanopyBlock(g, 188, 254, false);
        drawCanopyBlock(g, 528, 254, true);
        g.setColor(new Color(46, 62, 168));
        g.fill(new Rectangle2D.Double(452, 481, 63, 22));
        g.setColor(new Color(130, 146, 226));
        for (double yy = 484; yy < 503; yy += 4) g.fill(new Rectangle2D.Double(452, yy, 63, 1.6));
        g.setColor(new Color(150, 154, 162));
        g.fill(new Rectangle2D.Double(481, 456, 4, 12));
        g.fill(new Rectangle2D.Double(474, 460, 18, 2.6));
        drawClock(g, 484, 549, 33);

        // Tầng trệt: mái hiên, sảnh tối, cột tròn, cửa xanh
        g.setColor(new Color(214, 218, 224));
        g.fill(new Rectangle2D.Double(186, 598, 598, 22));
        g.setPaint(new GradientPaint(0, 620, new Color(78, 86, 100), 0, 700, new Color(36, 42, 52)));
        g.fill(new Rectangle2D.Double(240, 620, 500, 82));
        for (double dx : new double[] { 425, 507 }) {
            g.setColor(new Color(52, 70, 150));
            g.fill(new Rectangle2D.Double(dx, 630, 52, 72));
            g.setColor(new Color(134, 160, 200));
            g.fill(new Rectangle2D.Double(dx + 4, 636, 44, 64));
            g.setColor(new Color(52, 70, 150));
            g.setStroke(new BasicStroke(2f));
            g.draw(new Line2D.Double(dx + 26, 636, dx + 26, 700));
            g.setStroke(new BasicStroke(1f));
        }
        g.setColor(new Color(40, 44, 56));
        for (double lx = 270; lx < 720; lx += 38) g.fill(new Ellipse2D.Double(lx, 634, 16, 6));
        for (double cx : new double[] { 222, 352, 614, 746 }) drawColumn(g, cx, 620, 702, 28);
        for (double cx : new double[] { 372, 598 }) drawColumn(g, cx, 620, 702, 11);

        // Bậc thềm
        g.setColor(new Color(170, 172, 178));
        g.fill(new Rectangle2D.Double(140, 700, 680, 12));
        g.setColor(new Color(150, 152, 158));
        g.fill(new Rectangle2D.Double(130, 712, 700, 10));

        // Cây xanh trước tòa nhà: cây tán tròn + cọ
        drawPalm(g, 40, 705, 540, 8, r);
        drawRoundTree(g, 112, 705, 62, 118, 52, r);
        drawRoundTree(g, 866, 705, 70, 64, 46, r);
        drawPalm(g, 902, 705, 520, -12, r);
        drawPalm(g, 972, 705, 506, 6, r);
    }

    private static void drawRoundTree(Graphics2D g, double cx, double baseY, double trunkH, double rx, double ry, Random r) {
        g.setColor(new Color(90, 66, 46));
        g.fill(new Rectangle2D.Double(cx - 8, baseY - trunkH, 16, trunkH));
        Color[] greens = { new Color(56, 112, 58), new Color(74, 134, 66), new Color(46, 98, 52) };
        double topY = baseY - trunkH - ry * 0.55;
        for (int k = 0; k < 11; k++) {
            g.setColor(greens[k % 3]);
            double ex = cx + (r.nextDouble() - 0.5) * rx * 1.25;
            double ey = topY + (r.nextDouble() - 0.5) * ry * 0.9;
            double ew = rx * (0.7 + r.nextDouble() * 0.35), eh = ry * (0.75 + r.nextDouble() * 0.3);
            g.fill(new Ellipse2D.Double(ex - ew / 2, ey - eh / 2, ew, eh));
        }
        g.setColor(new Color(110, 164, 90, 120));
        g.fill(new Ellipse2D.Double(cx - rx * 0.4, topY - ry * 0.45, rx * 0.5, ry * 0.3));
    }

    private static void drawPalm(Graphics2D g, double x, double baseY, double topY, double lean, Random r) {
        double midY = (baseY + topY) / 2;
        Path2D trunk = new Path2D.Double();
        trunk.moveTo(x - 6, baseY);
        trunk.quadTo(x - 5 + lean * 0.5, midY, x + lean - 3, topY);
        trunk.lineTo(x + lean + 3, topY);
        trunk.quadTo(x + 5 + lean * 0.5, midY, x + 6, baseY);
        trunk.closePath();
        g.setColor(new Color(116, 104, 88));
        g.fill(trunk);
        g.setStroke(new BasicStroke(1f));
        g.setColor(new Color(88, 78, 66));
        for (double t = 0.06; t < 1; t += 0.085) {
            double yy = baseY + (topY - baseY) * t;
            double xx = x + lean * t * t;
            g.draw(new Line2D.Double(xx - 5, yy, xx + 5, yy));
        }
        double cx = x + lean, cy = topY;
        double[] angles = { -172, -148, -122, -98, -74, -50, -26, -4, 160, 20 };
        for (double deg : angles) {
            double a = Math.toRadians(deg);
            double len = 54 + r.nextDouble() * 18;
            double ex = cx + Math.cos(a) * len, ey = cy + Math.sin(a) * len * 0.5 + len * 0.42;
            Path2D f = new Path2D.Double();
            f.moveTo(cx, cy);
            f.quadTo(cx + Math.cos(a) * len * 0.55, cy + Math.sin(a) * len * 0.9 - 6, ex, ey);
            g.setStroke(new BasicStroke(6.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(new Color(52, 112, 62));
            g.draw(f);
            g.setStroke(new BasicStroke(2.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.setColor(new Color(100, 166, 92));
            g.draw(f);
        }
        g.setStroke(new BasicStroke(1f));
        g.setColor(new Color(96, 70, 46));
        g.fill(new Ellipse2D.Double(cx - 5, cy - 2, 10, 10));
    }
}
