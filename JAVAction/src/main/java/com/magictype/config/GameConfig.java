package com.magictype.config;

/**
 * Các hằng số cấu hình của game. Muốn đổi kích thước màn hình, số mạng, thời gian chiêu... thì sửa ở đây.
 */
public final class GameConfig {
    private GameConfig() { }

    // ---- Màn hình ----
    public static final int W = 960, H = 640;
    /** Mặt nước (kẻ địch chạm vào là mất mạng). */
    public static final int GROUND_Y = H - 118;

    // ---- Kẻ địch ----
    /** Chiều cao kẻ địch trên màn hình. */
    public static final int ENEMY_H = 60;
    /** Hệ số phóng to so với hình vẽ gốc (cao 46). */
    public static final double ES = ENEMY_H / 46.0;

    // ---- Luật chơi ----
    public static final int START_LIVES = 3;
    public static final int MAX_LIVES = 5;
    /** Số kẻ địch phải hạ để sang học kỳ mới. */
    public static final int ENEMIES_PER_LEVEL = 8;
    /** Một từ đang gõ dở sẽ bị xóa tiến độ nếu có quá nhiều phím liên tiếp không dính tới nó. */
    public static final int MAX_GAP = 4;

    // ---- Chiêu thức ----
    public static final double SLOW_SECONDS = 8;
    public static final double FREEZE_SECONDS = 4;
    public static final double BOOST_SECONDS = 10;
    /** Tốc độ rơi còn lại (35%) khi đang bị làm chậm. */
    public static final double SLOW_FACTOR = 0.35;

    // ---- Vị trí máy tính bỏ túi của sinh viên (nơi tia phép bắn ra) ----
    public static double staffX() { return W / 2.0 + 28; }
    public static double staffY() { return GROUND_Y - 84; }
}
