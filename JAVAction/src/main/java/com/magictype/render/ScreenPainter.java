package com.magictype.render;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;

import com.magictype.config.Fonts;
import com.magictype.data.SpellBook;
import com.magictype.game.Game;
import com.magictype.model.Spell;

import static com.magictype.config.GameConfig.H;
import static com.magictype.config.GameConfig.MAX_LIVES;
import static com.magictype.config.GameConfig.START_LIVES;
import static com.magictype.config.GameConfig.W;

/**
 * Vẽ các màn hình phủ lên game: menu, tạm dừng, kết thúc.
 */
class ScreenPainter {
    private final Game game;

    ScreenPainter(Game game) { this.game = game; }

    private void dim(Graphics2D g, int alpha) {
        g.setColor(new Color(10, 10, 30, alpha));
        g.fillRect(-10, -10, W + 20, H + 20);
    }

    private void centered(Graphics2D g, String s, int y) {
        FontMetrics fm = g.getFontMetrics();
        g.drawString(s, (W - fm.stringWidth(s)) / 2, y);
    }

    void drawMenu(Graphics2D g) {
        dim(g, 205);
        g.setFont(Fonts.BIG);
        g.setColor(new Color(255, 225, 80));
        centered(g, "JAVAction: BÁCH KHOA", 118);

        g.setFont(Fonts.MID);
        g.setColor(new Color(255, 170, 170));
        centered(g, "Sinh viên gõ Java, sống sót qua mùa ngập", 164);

        g.setFont(Fonts.SMALL);
        g.setColor(Color.WHITE);
        String[] lines = {
                "Học lại, nợ môn và các thầy khó tính bay xuống bằng bóng bay, mỗi quả mang một từ khóa Java.",
                "Gõ đúng từ trên bóng để làm nổ nó. Gõ nhiều từ cùng lúc được.",
                "Đừng để chúng chạm nước ngập — bạn có " + START_LIVES + " mạng (tối đa " + MAX_LIVES + ").",
                "Chiêu bổ trợ bay ngang trời: gõ tên chiêu để dùng.",
                "Backspace: xóa tiến độ các từ đang gõ     •     Esc: tạm dừng",
                "Java phân biệt chữ HOA / thường. Nhớ tắt bộ gõ tiếng Việt (Unikey / EVKey) trước khi chơi."
        };
        int y = 214;
        for (String l : lines) { centered(g, l, y); y += 27; }

        // Bảng chiêu thức
        y += 18;
        FontMetrics fmCode = g.getFontMetrics(Fonts.WORD), fmName = g.getFontMetrics(Fonts.NAME);
        int[] colW = new int[SpellBook.ALL.length];
        int totalW = 0;
        for (int i = 0; i < SpellBook.ALL.length; i++) {
            colW[i] = Math.max(fmCode.stringWidth(SpellBook.ALL[i].text), fmName.stringWidth(SpellBook.ALL[i].name)) + 26;
            totalW += colW[i];
        }
        int x = (W - totalW) / 2;
        for (int i = 0; i < SpellBook.ALL.length; i++) {
            Spell s = SpellBook.ALL[i];
            g.setFont(Fonts.WORD);
            g.setColor(s.color);
            g.drawString(s.text, x + (colW[i] - fmCode.stringWidth(s.text)) / 2, y);
            g.setFont(Fonts.NAME);
            g.setColor(new Color(225, 230, 240));
            g.drawString(s.name, x + (colW[i] - fmName.stringWidth(s.name)) / 2, y + 20);
            x += colW[i];
        }

        if ((int) (game.time * 2) % 2 == 0) {
            g.setFont(Fonts.MID);
            g.setColor(new Color(255, 225, 80));
            centered(g, "Nhấn ENTER để bắt đầu", 535);
        }
        if (game.highScore > 0) {
            g.setFont(Fonts.SMALL);
            g.setColor(new Color(200, 220, 255));
            centered(g, "Kỷ lục: " + game.highScore, 572);
        }
    }

    void drawPaused(Graphics2D g) {
        dim(g, 140);
        g.setFont(Fonts.BIG);
        g.setColor(Color.WHITE);
        centered(g, "TẠM DỪNG", H / 2 - 10);
        g.setFont(Fonts.SMALL);
        centered(g, "Nhấn Esc để chơi tiếp", H / 2 + 30);
    }

    void drawGameOver(Graphics2D g) {
        dim(g, 175);
        g.setFont(Fonts.BIG);
        g.setColor(new Color(255, 100, 100));
        centered(g, "BỊ BUỘC THÔI HỌC!", 150);

        int total = game.correctKeys + game.wrongKeys;
        int acc = total == 0 ? 0 : (int) Math.round(100.0 * game.correctKeys / total);

        g.setFont(Fonts.MID);
        g.setColor(Color.WHITE);
        centered(g, "Điểm: " + game.score, 215);
        if (game.newRecord) {
            g.setColor(new Color(255, 225, 80));
            centered(g, "KỶ LỤC MỚI!", 255);
        }

        g.setFont(Fonts.SMALL);
        g.setColor(new Color(210, 225, 255));
        String[] stats = {
                "Học kỳ đạt được: " + game.level,
                "Số từ đã gõ: " + game.wordsTyped,
                "Chiêu đã dùng: " + game.spellsCast,
                "Kẻ địch đã hạ: " + game.defeated,
                "Combo cao nhất: " + game.bestCombo,
                "Độ chính xác: " + acc + "%"
        };
        int y = 295;
        for (String s : stats) { centered(g, s, y); y += 28; }

        if ((int) (game.time * 2) % 2 == 0) {
            g.setFont(Fonts.MID);
            g.setColor(new Color(255, 225, 80));
            centered(g, "Nhấn ENTER để học lại", 495);
        }
    }
}
