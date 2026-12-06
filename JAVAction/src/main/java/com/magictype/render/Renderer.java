package com.magictype.render;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import com.magictype.game.Game;
import com.magictype.model.Enemy;
import com.magictype.model.GameState;
import com.magictype.model.Potion;

import static com.magictype.config.GameConfig.GROUND_Y;
import static com.magictype.config.GameConfig.H;
import static com.magictype.config.GameConfig.W;

/**
 * Điều phối việc vẽ một khung hình: gọi các painter theo đúng thứ tự lớp (nền -> kẻ địch -> sinh viên -> hiệu ứng -> HUD -> màn hình phủ).
 */
public class Renderer {
    private final Game game;
    private final BackgroundPainter background;
    private final EnemyPainter enemyPainter;
    private final PotionPainter potionPainter;
    private final StudentPainter student;
    private final EffectsPainter effects;
    private final HudPainter hud;
    private final ScreenPainter screens;
    private final MistakePainter mistakes; // mới bổ sung review


    public Renderer(Game game) {
        this.game = game;
        this.background = new BackgroundPainter(game);
        this.enemyPainter = new EnemyPainter(game);
        this.potionPainter = new PotionPainter(game);
        this.student = new StudentPainter(game);
        this.effects = new EffectsPainter(game);
        this.hud = new HudPainter(game);
        this.screens = new ScreenPainter(game);
        this.mistakes = new MistakePainter(game); // mới bổ sung review

    }

    /** Vẽ toàn bộ một khung hình lên g. */
    public void render(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Rung màn hình khi mất mạng
        if (game.shakeTimer > 0) {
            g.translate((game.rnd.nextDouble() - 0.5) * 10, (game.rnd.nextDouble() - 0.5) * 10);
        }

        // 1. Nền
        background.drawBackground(g);
        background.drawWaterBase(g);

        // 2. Kẻ địch
        for (Enemy e : game.enemies) enemyPainter.drawEnemy(g, e);

        // Phủ màu hồng khi đang đóng băng (alime)
        if (game.freezeTimer > 0) {
            g.setColor(new Color(255, 200, 225, 55));
            g.fillRect(-10, -10, W + 20, GROUND_Y + 10);
        }

        // 3. Chiêu thức bay ngang, sinh viên, nước phía trước
        for (Potion p : game.potions) potionPainter.drawPotion(g, p);
        student.drawStudent(g);
        background.drawWaterFront(g);
        background.drawDebris(g);

        // 4. Hiệu ứng
        effects.drawBolts(g);
        effects.drawShockwave(g);
        effects.drawParticles(g);
        effects.drawFloatTexts(g);
        background.drawRain(g);

        // 5. HUD
        if (game.state != GameState.MENU) {
            hud.drawHUD(g);
            hud.drawEffects(g);
            hud.drawLearnedPanel(g);
        }

        // 6. Nháy trắng (clear) và nháy đỏ (gõ sai)
        if (game.whiteTimer > 0) {
            g.setColor(new Color(255, 255, 255, (int) (200 * game.whiteTimer / 0.25)));
            g.fillRect(-10, -10, W + 20, H + 20);
        }
        if (game.flashTimer > 0) {
            g.setColor(new Color(255, 0, 0, (int) (90 * game.flashTimer / 0.18)));
            g.fillRect(-10, -10, W + 20, H + 20);
        }

        // 7. Màn hình phủ
        switch (game.state) {
            case MENU: screens.drawMenu(g); break;
            case PAUSED: screens.drawPaused(g); break;
            case GAME_OVER: // mới bổ sung review
                if (game.showReview) {
                    mistakes.drawReview(g);
                } else {
                    screens.drawGameOver(g);
                    mistakes.drawHint(g);
                }
                break;
            default: break;
        }
    }
}
