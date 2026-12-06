package com.magictype.render;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

import com.magictype.config.Fonts;
import com.magictype.game.Game;
import com.magictype.game.MistakeLog;

import static com.magictype.config.GameConfig.H;
import static com.magictype.config.GameConfig.W;

/**
 * Vẽ phần "ôn lại từ khóa gõ sai" sau khi thua: một dòng gợi ý trên màn hình game over,
 * và một trang riêng (bấm TAB) liệt kê từ khóa, nghĩa và số lần gõ sai.
 */
class MistakePainter {
    /** Số dòng tối đa hiện trên trang ôn lại. */
    private static final int MAX_ROWS = 5;
    private static final Font KEYWORD = Fonts.WORD.deriveFont(24f);

    private final Game game;

    MistakePainter(Game game) { this.game = game; }

    private void centered(Graphics2D g, String s, int y) {
        FontMetrics fm = g.getFontMetrics();
        g.drawString(s, (W - fm.stringWidth(s)) / 2, y);
    }

    /** Cắt bớt chuỗi và thêm "…" nếu dài quá maxW pixel. */
    private String fit(String s, FontMetrics fm, int maxW) {
        if (fm.stringWidth(s) <= maxW) return s;
        while (s.length() > 1 && fm.stringWidth(s + "…") > maxW) s = s.substring(0, s.length() - 1);
        return s + "…";
    }

    /** Dòng gợi ý nhỏ, vẽ chồng lên màn hình game over cũ (chỉ hiện khi có từ gõ sai). */
    void drawHint(Graphics2D g) {
        if (game.mistakes.isEmpty()) return;
        g.setFont(Fonts.SMALL);
        g.setColor(new Color(255, 190, 190));
        centered(g, "Nhấn TAB để xem các từ khóa bạn đã gõ sai", 540);
    }

    /** Trang ôn lại: thay thế hẳn màn hình game over cũ khi game.showReview = true. */
    void drawReview(Graphics2D g) {
        g.setColor(new Color(10, 10, 30, 215));
        g.fillRect(-10, -10, W + 20, H + 20);

        g.setFont(Fonts.BIG);
        g.setColor(new Color(255, 225, 80));
        centered(g, "TỪ KHÓA GÕ SAI", 105);

        g.setFont(Fonts.SMALL);
        g.setColor(new Color(200, 220, 255));
        centered(g, "Ôn lại một chút để lần sau gõ đúng nhé!", 142);

        MistakeLog log = game.mistakes;
        if (log.isEmpty()) {
            g.setFont(Fonts.MID);
            g.setColor(Color.WHITE);
            centered(g, "Lần này bạn không gõ sai từ khóa nào!", 320);
        } else {
            drawRows(g, log);
        }

        g.setFont(Fonts.SMALL);
        g.setColor(new Color(255, 225, 80));
        centered(g, "TAB: quay lại     •     ENTER: học lại", 605);
    }

    private void drawRows(Graphics2D g, MistakeLog log) {
        int cardX = 120, cardW = W - 240, cardH = 62, top = 175, step = 74;
        List<MistakeLog.Entry> rows = log.top(MAX_ROWS);

        for (int i = 0; i < rows.size(); i++) {
            MistakeLog.Entry e = rows.get(i);
            int y = top + i * step;

            g.setColor(new Color(30, 30, 65, 225));
            g.fill(new RoundRectangle2D.Double(cardX, y, cardW, cardH, 16, 16));

            // Từ khóa
            g.setFont(KEYWORD);
            g.setColor(new Color(255, 225, 80));
            g.drawString(e.word.text, cardX + 20, y + 28);

            // Số lần gõ sai (căn phải)
            String times = "sai " + e.count + " lần";
            g.setFont(Fonts.UI);
            g.setColor(new Color(255, 120, 120));
            g.drawString(times, cardX + cardW - 20 - g.getFontMetrics().stringWidth(times), y + 28);

            // Nghĩa tiếng Việt
            g.setFont(Fonts.SMALL);
            g.setColor(new Color(220, 225, 240));
            g.drawString(fit(e.word.meaning, g.getFontMetrics(), cardW - 40), cardX + 20, y + 51);
        }

        int more = log.size() - rows.size();
        if (more > 0) {
            g.setFont(Fonts.SMALL);
            g.setColor(new Color(200, 200, 220));
            centered(g, "… và " + more + " từ khóa khác", top + rows.size() * step + 12);
        }
    }
}