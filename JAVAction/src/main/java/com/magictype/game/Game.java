package com.magictype.game;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import com.magictype.config.Fonts;
import com.magictype.data.HighScoreStore;
import com.magictype.model.Bolt;
import com.magictype.model.Enemy;
import com.magictype.model.FloatText;
import com.magictype.model.GameState;
import com.magictype.model.Particle;
import com.magictype.model.Potion;
import com.magictype.model.Typable;
import com.magictype.model.Word;

import static com.magictype.config.GameConfig.ENEMY_H;
import static com.magictype.config.GameConfig.GROUND_Y;
import static com.magictype.config.GameConfig.H;
import static com.magictype.config.GameConfig.SLOW_FACTOR;
import static com.magictype.config.GameConfig.START_LIVES;
import static com.magictype.config.GameConfig.W;

/**
 * Trạng thái và vòng lặp cập nhật của game. Lớp này KHÔNG biết gì về giao diện hay việc vẽ.
 */
public class Game {

    // ---------- Trạng thái chung ----------
    public GameState state = GameState.MENU;
    public double time;

    // ---------- Đối tượng trên màn hình ----------
    public final List<Enemy> enemies = new ArrayList<>();
    public final List<Potion> potions = new ArrayList<>();
    public final List<Particle> particles = new ArrayList<>();
    public final List<FloatText> texts = new ArrayList<>();
    public final List<Bolt> bolts = new ArrayList<>();
    public final Random rnd = new Random();

    // ---------- Các hệ thống con ----------
    public final Scenery scenery = new Scenery(rnd);
    public final ParticleEffects effects = new ParticleEffects(this);
    public final Spawner spawner = new Spawner(this);
    public final TypingSystem typing = new TypingSystem(this);
    public final SpellCaster spells = new SpellCaster(this);
    private final HighScoreStore store = new HighScoreStore();
    public final MistakeLog mistakes = new MistakeLog(); //bổ sung review

    // ---------- Điểm số / thống kê ----------
    public int score, lives, level, defeated, combo, bestCombo;
    public int wordsTyped, spellsCast, correctKeys, wrongKeys, highScore;
    public boolean newRecord;
    public boolean showReview; //bổ sung review

    // ---------- Bộ đếm giờ ----------
    /** Đếm ngược tới lần sinh kẻ địch / lọ phép kế tiếp. */
    public double spawnTimer, potionTimer;
    /** Thời gian còn lại của các chiêu đang có hiệu lực. */
    public double slowTimer, freezeTimer, boostTimer;
    /** Thời gian còn lại của các hiệu ứng hình ảnh. */
    public double flashTimer, shakeTimer, learnedTimer, shockTimer, whiteTimer;
    public Color shockColor = Color.WHITE;
    /** Từ / chiêu vừa học, hiện ở thanh dưới màn hình. */
    public Word lastLearned;

    public Game() {
        highScore = store.load();
    }

    // ---------- Bắt đầu / kết thúc ----------
    public void startGame() {
        enemies.clear();
        potions.clear();
        particles.clear();
        texts.clear();
        bolts.clear();
        lastLearned = null;
        score = 0;
        lives = START_LIVES;
        level = 1;
        defeated = 0;
        combo = 0;
        bestCombo = 0;
        wordsTyped = 0;
        spellsCast = 0;
        correctKeys = 0;
        wrongKeys = 0;
        newRecord = false;
        mistakes.clear(); //bổ sung review
        showReview = false; //bổ sung review
        spawnTimer = 1.0;
        potionTimer = 8.0;
        flashTimer = 0;
        shakeTimer = 0;
        learnedTimer = 0;
        slowTimer = 0;
        freezeTimer = 0;
        boostTimer = 0;
        shockTimer = 0;
        whiteTimer = 0;
        state = GameState.PLAYING;
    }

    public void gameOver() {
        state = GameState.GAME_OVER;
        potions.clear();
        if (score > highScore) {
            highScore = score;
            newRecord = true;
            store.save(highScore);
        }
    }

    // ---------- Hệ số ảnh hưởng bởi chiêu ----------
    /** Hệ số tốc độ rơi của kẻ địch, bị ảnh hưởng bởi chiêu sleep() / alime(). */
    public double speedMul() { return freezeTimer > 0 ? 0 : (slowTimer > 0 ? SLOW_FACTOR : 1.0); }

    public int scoreMul() { return boostTimer > 0 ? 2 : 1; }

    // ---------- Điều khiển từ bàn phím ----------
    public void pressEnter() {
        if (state == GameState.MENU || state == GameState.GAME_OVER) startGame();
    }
    public void pressTab() { // bổ sung review
        if (state == GameState.GAME_OVER) showReview = !showReview;
    }
    

    public void togglePause() {
        if (state == GameState.PLAYING) state = GameState.PAUSED;
        else if (state == GameState.PAUSED) state = GameState.PLAYING;
    }

    public void pressBackspace() {
        if (state == GameState.PLAYING) resetAllProgress();
    }

    /** Người chơi gõ một ký tự (đã lọc phím điều khiển). */
    public void keyTyped(char c) {
        if (state != GameState.PLAYING) return;
        if (Character.isISOControl(c) || Character.isWhitespace(c)) return;
        typing.typeChar(c);
    }

    // ---------- Truy vấn nhanh (chuyển tiếp sang TypingSystem) ----------
    public void typeChar(char c) { typing.typeChar(c); }
    public void resetAllProgress() { typing.resetAllProgress(); }
    public boolean anyProgress() { return typing.anyProgress(); }
    public List<Typable> allTargets() { return typing.allTargets(); }

    // ---------- Vòng lặp ----------
    /** Gọi mỗi khung hình với dt = số giây trôi qua. */
    public void update(double dt) {
        time += dt;
        scenery.updateClouds(dt);
        if (state == GameState.PLAYING) updateGame(dt);
        if (state != GameState.PAUSED) updateEffects(dt);
    }

    public void updateGame(double dt) {
        slowTimer = Math.max(0, slowTimer - dt);
        freezeTimer = Math.max(0, freezeTimer - dt);
        boostTimer = Math.max(0, boostTimer - dt);
        double mul = speedMul();

        // Sinh kẻ địch (tạm ngừng khi đang đóng băng)
        if (freezeTimer <= 0) spawnTimer -= dt;
        if (spawnTimer <= 0) {
            long alive = enemies.stream().filter(en -> !en.dead).count();
            if (alive < Difficulty.maxOnScreen(level)) spawner.spawnEnemy();
            spawnTimer = Difficulty.spawnInterval(level);
        }

        // Sinh lọ phép
        potionTimer -= dt;
        if (potionTimer <= 0) {
            if (potions.isEmpty()) spawner.spawnPotion();
            potionTimer = 14 + rnd.nextDouble() * 8;
        }
        updatePotions(dt);

        for (Iterator<Enemy> it = enemies.iterator(); it.hasNext(); ) {
            Enemy e = it.next();
            if (!e.dead) {
                e.phase += dt * 2 * mul;
                e.y += e.speed * mul * dt;
                if (e.y + ENEMY_H >= GROUND_Y) {
                    // Kẻ địch chạm mặt nước -> mất mạng
                    it.remove();
                    lives--;
                    combo = 0;
                    shakeTimer = 0.4;
                    effects.splash(e.x, GROUND_Y, 36);
                    texts.add(new FloatText(e.x, GROUND_Y - 60, "-1 mạng", new Color(255, 90, 80), Fonts.UI));
                    if (lives <= 0) { gameOver(); return; }
                }
            } else {
                e.phase += dt * 2;
                e.vy += 1200 * dt;
                e.y += e.vy * dt;
                e.angle += dt * 8;
                if (e.y + ENEMY_H * 0.5 >= GROUND_Y + 8 || e.y > H + 60) {
                    // Rơi tòm xuống nước
                    effects.splash(e.x, GROUND_Y + 2, 18);
                    it.remove();
                }
            }
        }
    }

    private void updatePotions(double dt) {
        for (Iterator<Potion> it = potions.iterator(); it.hasNext(); ) {
            Potion p = it.next();
            p.x += p.vx * dt;
            p.phase += dt * 3;
            p.y = p.baseY + Math.sin(p.phase) * 10;
            if (rnd.nextDouble() < 0.35) effects.spark(p.x, p.y + 14, p.spell.color);
            if ((p.vx > 0 && p.x > W + 120) || (p.vx < 0 && p.x < -120)) it.remove();
        }
    }

    /** Hiệu ứng (hạt, chữ nổi, tia phép, mưa...) và các bộ đếm giờ hình ảnh. */
    public void updateEffects(double dt) {
        for (Iterator<Particle> it = particles.iterator(); it.hasNext(); ) {
            Particle p = it.next();
            p.vy += 420 * dt;
            p.x += p.vx * dt;
            p.y += p.vy * dt;
            p.life -= dt;
            if (p.life <= 0 || (p.splash && p.vy > 0 && p.y > GROUND_Y + 4)) it.remove();
        }
        for (Iterator<FloatText> it = texts.iterator(); it.hasNext(); ) {
            FloatText t = it.next();
            t.y -= 40 * dt;
            t.life -= dt;
            if (t.life <= 0) it.remove();
        }
        for (Iterator<Bolt> it = bolts.iterator(); it.hasNext(); ) {
            Bolt b = it.next();
            b.life -= dt;
            if (b.life <= 0) it.remove();
        }
        scenery.updateRainAndDebris(dt);
        flashTimer = Math.max(0, flashTimer - dt);
        shakeTimer = Math.max(0, shakeTimer - dt);
        learnedTimer = Math.max(0, learnedTimer - dt);
        shockTimer = Math.max(0, shockTimer - dt);
        whiteTimer = Math.max(0, whiteTimer - dt);
    }
}
