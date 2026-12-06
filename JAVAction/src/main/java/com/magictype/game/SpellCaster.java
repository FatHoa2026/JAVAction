package com.magictype.game;

import java.util.ArrayList;

import com.magictype.config.Fonts;
import com.magictype.model.Balloon;
import com.magictype.model.Bolt;
import com.magictype.model.Enemy;
import com.magictype.model.FloatText;
import com.magictype.model.Potion;
import com.magictype.model.Spell;
import com.magictype.model.Word;

import static com.magictype.config.GameConfig.BOOST_SECONDS;
import static com.magictype.config.GameConfig.FREEZE_SECONDS;
import static com.magictype.config.GameConfig.H;
import static com.magictype.config.GameConfig.MAX_LIVES;
import static com.magictype.config.GameConfig.SLOW_SECONDS;
import static com.magictype.config.GameConfig.W;
import static com.magictype.config.GameConfig.staffX;
import static com.magictype.config.GameConfig.staffY;

/**
 * Thực hiện hiệu ứng của từng chiêu khi người chơi gõ xong tên chiêu.
 */
public class SpellCaster {
    private final Game game;

    public SpellCaster(Game game) { this.game = game; }

    public void cast(Potion p) {
        game.potions.remove(p);
        game.spellsCast++;
        game.combo++;
        game.bestCombo = Math.max(game.bestCombo, game.combo);
        game.score += 50 * game.scoreMul();

        Spell s = p.spell;
        game.bolts.add(new Bolt(staffX(), staffY(), p.x, p.y));
        game.effects.burst(p.x, p.y, s.color, 34);
        game.lastLearned = new Word(0, s.text, s.name + ": " + s.meaning);
        game.learnedTimer = 6;
        game.shockTimer = 0.6;
        game.shockColor = s.color;
        game.texts.add(new FloatText(W / 2.0, H / 2.0 - 90, s.name + "!", s.color, Fonts.MID));

        switch (s.type) {
            case CLEAR_ALL:
                game.whiteTimer = 0.25;
                for (Enemy e : new ArrayList<>(game.enemies)) {
                    if (e.dead) continue;
                    for (Balloon b : e.balloons) game.typing.popBalloon(b, false);
                }
                break;
            case KILL_LOWEST:
                Enemy lowest = null;
                for (Enemy e : game.enemies) {
                    if (!e.dead && (lowest == null || e.y > lowest.y)) lowest = e;
                }
                if (lowest != null) {
                    for (Balloon b : lowest.balloons) game.typing.popBalloon(b, false);
                }
                break;
            case HEAL:
                game.lives = Math.min(MAX_LIVES, game.lives + 1);
                break;
            case DOUBLE_SCORE:
                game.boostTimer = BOOST_SECONDS;
                break;
        }
    }
}
