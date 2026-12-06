package com.magictype.game;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import com.magictype.config.Fonts;
import com.magictype.model.Balloon;
import com.magictype.model.Bolt;
import com.magictype.model.Enemy;
import com.magictype.model.FloatText;
import com.magictype.model.Potion;
import com.magictype.model.Typable;

import static com.magictype.config.GameConfig.ENEMIES_PER_LEVEL;
import static com.magictype.config.GameConfig.H;
import static com.magictype.config.GameConfig.MAX_GAP;
import static com.magictype.config.GameConfig.W;
import static com.magictype.config.GameConfig.staffX;
import static com.magictype.config.GameConfig.staffY;

/**
 * Xử lý gõ phím: mỗi phím được gửi tới TẤT CẢ bóng / lọ phép, nên gõ được nhiều từ cùng lúc. Cũng xử lý nổ bóng và tính điểm.
 */
public class TypingSystem {
    private final Game game;

    public TypingSystem(Game game) { this.game = game; }

    /** Mọi thứ hiện đang có thể gõ: bóng còn sống và lọ phép. */
    public List<Typable> allTargets() {
        List<Typable> list = new ArrayList<>();
        for (Enemy e : game.enemies) {
            if (e.dead) continue;
            for (Balloon b : e.balloons) if (!b.popped) list.add(b);
        }
        list.addAll(game.potions);
        return list;
    }

    public boolean anyProgress() {
        for (Typable t : allTargets()) if (t.typed > 0) return true;
        return false;
    }

    /**
     * Mỗi phím gõ được gửi tới TẤT CẢ bóng / lọ phép:
     *  - nếu phím đúng là chữ kế tiếp của từ nào thì từ đó tiến thêm một chữ (kể cả từ chưa bắt đầu);
     *  - nếu không khớp thì từ đó đứng yên, quá MAX_GAP phím liền không tiến thì bị xóa tiến độ;
     *  - nếu phím không làm tiến bất kỳ từ nào thì tính là gõ sai.
     * Nhờ vậy gõ "inew" vẫn làm nổ "new" trong khi "int" đang gõ dở.
     */
    public void typeChar(char c) {
        List<Typable> completed = new ArrayList<>();
        boolean advanced = false;
        List<Balloon> inProgress = new ArrayList<>(); // mói bổ sung review
        for (Typable t : allTargets()) if (t instanceof Balloon && t.typed > 0) inProgress.add((Balloon) t); // mới bổ sung review

        for (Typable t : allTargets()) {
            if (t.typed >= t.text.length()) continue;
            if (t.text.charAt(t.typed) == c) {
                t.typed++;
                t.idle = 0;
                advanced = true;
                if (t.typed >= t.text.length()) completed.add(t);
            } else if (t.text.charAt(0) == c) {
                // Gõ lại chữ đầu: bắt đầu lại từ này
                t.typed = 1;
                t.idle = 0;
                advanced = true;
            } else if (t.typed > 0 && ++t.idle > MAX_GAP) {
                t.resetProgress();
            }
        }

        if (advanced) { // mới bổ sung review
            game.correctKeys++;
        } else {
            miss();
            for (Balloon b : inProgress) game.mistakes.record(b.word);
        }

        for (Typable t : completed) {
            if (t instanceof Balloon) popBalloon((Balloon) t, true);
            else if (t instanceof Potion) game.spells.cast((Potion) t);
        }
    }

    public void resetAllProgress() {
        for (Typable t : allTargets()) t.resetProgress();
    }

    private void miss() {
        game.wrongKeys++;
        game.combo = 0;
        game.flashTimer = 0.18;
    }

    /** typedByPlayer = true: nổ do gõ đủ từ; false: nổ do chiêu thức (không tính game.combo). */
    public void popBalloon(Balloon b, boolean typedByPlayer) {
        if (b.popped || b.owner.dead) return;
        b.popped = true;

        int pts;
        if (typedByPlayer) {
            game.combo++;
            game.bestCombo = Math.max(game.bestCombo, game.combo);
            game.wordsTyped++;
            pts = b.word.text.length() * 10 * (1 + game.combo / 5) * game.scoreMul();
            game.lastLearned = b.word;
            game.learnedTimer = 5;
        } else {
            pts = 10 * game.scoreMul();
        }
        game.score += pts;

        double bx = b.cx(), by = b.cy();
        game.effects.burst(bx, by, b.color, typedByPlayer ? 24 : 14);
        game.bolts.add(new Bolt(staffX(), staffY(), bx, by));
        game.texts.add(new FloatText(bx, by - 30, "+" + pts, new Color(255, 230, 80), Fonts.UI));

        if (b.owner.allPopped()) killEnemy(b.owner);
    }

    private void killEnemy(Enemy e) {
        e.dead = true;
        e.vy = -160;
        game.defeated++;
        game.score += 25 * game.level * game.scoreMul();
        int newLevel = 1 + game.defeated / ENEMIES_PER_LEVEL;
        if (newLevel > game.level) {
            game.level = newLevel;
            game.texts.add(new FloatText(W / 2.0, H / 2.0 - 20, "HỌC KỲ " + game.level + "!", new Color(255, 240, 120), Fonts.MID));
        }
    }
}
