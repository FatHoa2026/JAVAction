package com.magictype.game;

import java.awt.FontMetrics;
import java.util.ArrayList;
import java.util.List;

import com.magictype.config.Fonts;
import com.magictype.data.Palette;
import com.magictype.data.SpellBook;
import com.magictype.data.WordBank;
import com.magictype.model.Balloon;
import com.magictype.model.Enemy;
import com.magictype.model.EnemyType;
import com.magictype.model.Potion;
import com.magictype.model.Spell;
import com.magictype.model.SpellType;
import com.magictype.model.Word;

import static com.magictype.config.GameConfig.ENEMY_H;
import static com.magictype.config.GameConfig.MAX_LIVES;
import static com.magictype.config.GameConfig.W;

/**
 * Sinh kẻ địch (kèm bóng và từ khóa) và các lọ phép.
 */
public class Spawner {
    private final Game game;

    public Spawner(Game game) { this.game = game; }

    public void spawnEnemy() {
        Enemy e = new Enemy();
        double r = game.rnd.nextDouble();
        double teacherChance = game.level < 3 ? 0.12 : 0.34;
        if (r < teacherChance) e.type = EnemyType.THAY;
        else e.type = (game.rnd.nextBoolean() ? EnemyType.HOC_LAI : EnemyType.NO_MON);
        e.variant = game.rnd.nextInt(3);
        e.phase = game.rnd.nextDouble() * Math.PI * 2;

        int n = 1 + game.rnd.nextInt(Difficulty.maxBalloons(game.level));
        FontMetrics fm = Fonts.metrics(Fonts.WORD);
        double gap = 10, total = 0;
        for (int i = 0; i < n; i++) {
            Word wd = pickWord(e);
            if (wd == null) break;
            Balloon b = new Balloon(wd, e, Palette.BALLOON_COLORS[game.rnd.nextInt(Palette.BALLOON_COLORS.length)]);
            b.w = Math.max(56, fm.stringWidth(wd.text) + 30);
            e.balloons.add(b);
            total += b.w;
        }
        if (e.balloons.isEmpty()) return;
        total += gap * (e.balloons.size() - 1);

        double cur = -total / 2;
        for (int i = 0; i < e.balloons.size(); i++) {
            Balloon b = e.balloons.get(i);
            b.offX = cur + b.w / 2;
            b.offY = -72 - (i % 2 == 1 ? 28 : 0);
            cur += b.w + gap;
        }

        // Nhiều bóng hơn thì rơi chậm hơn một chút; thầy khó tính rơi nhanh hơn một chút
        double typeMul = e.type == EnemyType.THAY ? 1.1 : (e.type == EnemyType.NO_MON ? 0.95 : 1.0);
        e.speed = Difficulty.baseSpeed(game.level) * typeMul * (0.85 + game.rnd.nextDouble() * 0.3) / (1 + 0.12 * (e.balloons.size() - 1));

        // Chọn vị trí x cách xa các kẻ địch khác vừa xuất hiện để bóng không chồng lên nhau
        double margin = 20 + total / 2;
        e.x = W / 2.0;
        if (W - 2 * margin > 0) {
            double bestDist = -1;
            for (int attempt = 0; attempt < 12; attempt++) {
                double cand = margin + game.rnd.nextDouble() * (W - 2 * margin);
                double minDist = Double.MAX_VALUE;
                for (Enemy other : game.enemies) {
                    if (other.dead || other.y > 220) continue;
                    minDist = Math.min(minDist, Math.abs(other.x - cand));
                }
                if (minDist > bestDist) { bestDist = minDist; e.x = cand; }
            }
        }
        e.y = -ENEMY_H - 5;
        game.enemies.add(e);
    }

    /** Chọn từ chưa xuất hiện trên màn hình, ưu tiên chữ cái đầu chưa trùng để dễ phân biệt. */
    private Word pickWord(Enemy creating) {
        List<Word> pool = new ArrayList<>();
        for (Word wd : WordBank.ALL) if (wd.tier <= Difficulty.maxTier(game.level)) pool.add(wd);

        List<Balloon> active = new ArrayList<>();
        for (Enemy en : game.enemies)
            for (Balloon b : en.balloons) if (!b.popped) active.add(b);
        active.addAll(creating.balloons);

        Word fallback = null;
        for (int attempt = 0; attempt < 40; attempt++) {
            Word cand = pool.get(game.rnd.nextInt(pool.size()));
            boolean sameWord = false, sameFirst = false;
            for (Balloon b : active) {
                if (b.word == cand) sameWord = true;
                if (b.word.text.charAt(0) == cand.text.charAt(0)) sameFirst = true;
            }
            if (sameWord) continue;
            if (!sameFirst) return cand;
            if (fallback == null) fallback = cand;
        }
        return fallback;
    }

    public void spawnPotion() {
        List<Spell> pool = new ArrayList<>();
        for (Spell s : SpellBook.ALL) {
            if (s.type == SpellType.HEAL && game.lives >= MAX_LIVES) continue;
            if (s.type == SpellType.DOUBLE_SCORE && game.boostTimer > 0) continue;
            
            pool.add(s);
        }
        Potion p = new Potion(pool.get(game.rnd.nextInt(pool.size())));
        boolean leftToRight = game.rnd.nextBoolean();
        p.x = leftToRight ? -70 : W + 70;
        p.vx = (leftToRight ? 1 : -1) * (85 + game.rnd.nextDouble() * 30);
        p.baseY = 95 + game.rnd.nextDouble() * 170;
        p.phase = game.rnd.nextDouble() * Math.PI * 2;
        p.y = p.baseY;
        game.potions.add(p);
    }
}
