package com.magictype.data;

import java.util.prefs.Preferences;

/**
 * Lưu / đọc kỷ lục điểm trong máy (java.util.prefs).
 */
public class HighScoreStore {
    private Preferences prefs;

    public HighScoreStore() {
        try {
            prefs = Preferences.userRoot().node("magic_type_java");
        } catch (Exception ignored) {
            prefs = null;
        }
    }

    public int load() {
        if (prefs == null) return 0;
        try {
            return prefs.getInt("highScore", 0); //prefs tìm highScore và trả về highscore hiện tại
        } catch (Exception ignored) {
            return 0;
        }
    }

    public void save(int score) {
        if (prefs == null) return;
        try {
            prefs.putInt("highScore", score);
        } catch (Exception ignored) { }
    }
}
