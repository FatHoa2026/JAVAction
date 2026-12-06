package com.magictype.render;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;

import com.magictype.config.Fonts;
import com.magictype.game.Game;
import com.magictype.model.Balloon;
import com.magictype.model.Enemy;
import com.magictype.model.EnemyType;
import com.magictype.render.sprite.HocLaiSprite;
import com.magictype.render.sprite.NoMonSprite;
import com.magictype.render.sprite.ThaySprite;

import static com.magictype.config.GameConfig.ENEMY_H;
import static com.magictype.config.GameConfig.ES;

/**
 * Vẽ kẻ địch (chọn hình theo loại), dây bóng và các quả bóng chứa từ khóa.
 */
class EnemyPainter {
    private final Game game;

    EnemyPainter(Game game) { this.game = game; }

    void drawEnemy(Graphics2D g, Enemy e) {
        double kx = e.x + e.sway(), ky = e.y;
        double handX = kx + 7 * ES, handY = ky - 4 * ES;

        // Dây bóng
        g.setStroke(new BasicStroke(1.3f));
        g.setColor(new Color(50, 50, 60, 170));
        for (Balloon b : e.balloons) {
            if (!b.popped) g.draw(new Line2D.Double(handX, handY, b.cx(), b.cy() + b.h / 2 + 5));
        }

        // Vẽ nhân vật ở tọa độ riêng (0,0) rồi xoay / phóng to
        AffineTransform old = g.getTransform();
        g.translate(kx, ky);
        g.rotate(e.angle, 0, ENEMY_H / 2.0);
        g.scale(ES, ES);
        switch (e.type) {
            case HOC_LAI: HocLaiSprite.draw(g, 0, 0, e.variant); break;
            case NO_MON: NoMonSprite.draw(g, 0, 0, e.variant); break;
            default: ThaySprite.draw(g, 0, 0, e.variant); break;
        }
        g.setTransform(old);

        if (!e.dead) {
            // Nhãn loại kẻ địch dưới chân
            String label = e.type == EnemyType.HOC_LAI ? "HỌC LẠI" : (e.type == EnemyType.NO_MON ? "NỢ MÔN" : "THẦY KHÓ");
            g.setFont(Fonts.TAG);
            FontMetrics fm = g.getFontMetrics();
            float tx = (float) (kx - fm.stringWidth(label) / 2.0);
            float ty = (float) (ky + ENEMY_H + 14);
            g.setColor(new Color(0, 0, 0, 170));
            g.drawString(label, tx + 1, ty + 1);
            g.setColor(Color.WHITE);
            g.drawString(label, tx, ty);

            // Chữ "zZ" khi đang bị làm chậm bởi sleep()
            if (game.slowTimer > 0 && game.freezeTimer <= 0) {
                g.setFont(Fonts.UI);
                g.setColor(new Color(80, 60, 190, 220));
                g.drawString("zZ", (float) (kx + 16), (float) (ky + 6 + Math.sin(game.time * 3 + e.phase) * 3));
            }
        }

        for (Balloon b : e.balloons) if (!b.popped) drawBalloon(g, b);
    }

    void drawBalloon(Graphics2D g, Balloon b) {
        double cx = b.cx(), cy = b.cy(), w = b.w, h = b.h;

        // Quầng sáng cho mọi bóng đang được gõ dở
        if (b.typed > 0) {
            float pulse = (float) (0.5 + 0.5 * Math.sin(game.time * 10));
            g.setColor(new Color(255, 240, 120, (int) (80 + 90 * pulse)));
            g.fill(new Ellipse2D.Double(cx - w / 2 - 7, cy - h / 2 - 7, w + 14, h + 14));
        }

        // Nút buộc
        Path2D knot = new Path2D.Double();
        knot.moveTo(cx - 5, cy + h / 2 + 6);
        knot.lineTo(cx + 5, cy + h / 2 + 6);
        knot.lineTo(cx, cy + h / 2 - 1);
        knot.closePath();
        g.setColor(b.color.darker());
        g.fill(knot);

        // Thân bóng
        g.setColor(b.color);
        g.fill(new Ellipse2D.Double(cx - w / 2, cy - h / 2, w, h));
        g.setColor(new Color(255, 255, 255, 90));
        g.fill(new Ellipse2D.Double(cx - w / 2 + 9, cy - h / 2 + 5, w * 0.28, h * 0.3));
        g.setStroke(new BasicStroke(2f));
        g.setColor(b.color.darker());
        g.draw(new Ellipse2D.Double(cx - w / 2, cy - h / 2, w, h));
        g.setStroke(new BasicStroke(1f));

        // Chữ: phần đã gõ màu vàng, phần còn lại màu trắng
        g.setFont(Fonts.WORD);
        FontMetrics fm = g.getFontMetrics();
        String t = b.word.text;
        String done = t.substring(0, b.typed);
        String rest = t.substring(b.typed);
        float tx = (float) (cx - fm.stringWidth(t) / 2.0);
        float ty = (float) (cy + (fm.getAscent() - fm.getDescent()) / 2.0);

        g.setColor(new Color(0, 0, 0, 130));
        g.drawString(t, tx + 1.5f, ty + 1.5f);
        g.setColor(new Color(255, 232, 70));
        g.drawString(done, tx, ty);
        g.setColor(Color.WHITE);
        g.drawString(rest, tx + fm.stringWidth(done), ty);
    }
}
