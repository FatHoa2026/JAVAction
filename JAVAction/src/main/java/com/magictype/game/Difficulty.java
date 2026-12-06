package com.magictype.game;

/**
 * Độ khó theo học kỳ (level). Muốn game dễ / khó hơn thì chỉnh các công thức ở đây.
 */
public final class Difficulty {
    private Difficulty() { }

    public static double baseSpeed(int level)     { return 32 + level * 7; }
    public static double spawnInterval(int level) { return Math.max(1.1, 3.4 - level * 0.22); }
    public static int maxOnScreen(int level)      { return Math.min(6, 2 + level / 2); }
    /** Số bóng tối đa trên một kẻ địch. */
    public static int maxBalloons(int level)      { return level < 3 ? 1 : (level < 6 ? 2 : 3); }
    /** Độ khó tối đa của từ khóa được chọn. */
    public static int maxTier(int level)          { return level <= 2 ? 1 : (level <= 4 ? 2 : 3); }
}
