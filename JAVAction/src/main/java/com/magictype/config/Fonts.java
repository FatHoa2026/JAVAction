package com.magictype.config;

import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

/**
 * Các font dùng trong game.
 */
public final class Fonts {
    private Fonts() { } //ko dc khởi tạo object ngoài

    public static final Font WORD = new Font(Font.MONOSPACED, Font.BOLD, 17);
    public static final Font UI = new Font(Font.SANS_SERIF, Font.BOLD, 18);
    public static final Font SMALL = new Font(Font.SANS_SERIF, Font.PLAIN, 17);
    public static final Font NAME = new Font(Font.SANS_SERIF, Font.BOLD, 13);
    public static final Font TAG = new Font(Font.SANS_SERIF, Font.BOLD, 11);
    public static final Font BIG = new Font(Font.SANS_SERIF, Font.BOLD, 56);
    public static final Font MID = new Font(Font.SANS_SERIF, Font.BOLD, 30);

    private static final Graphics2D MEASURE =
            new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB).createGraphics(); //TYPE_INT_ARGB là cách mỗi pixel đc định nghĩa màu
/*Trg Java Swing/AWT, để đo được độ dài (chiều rộng/chiều cao tính bằng pixel) của một dòng chữ, bạn bắt buộc phải có một đối tượng `Graphics2D` (đối tượng vẽ đồ họa) để lấy `FontMetrics`.
  Tuy nhiên, đối tượng `Graphics2D` thông thường chỉ xuất hiện khi màn hình đang thực sự vẽ (trong hàm `paintComponent(Graphics g)`). 
  vì thế  đối tượng measure lớp graphics2d đc tạo trước để dùng getFontMetrics ở dưới 
*/
    
    /** Đo kích thước chữ mà không cần có sẵn một Graphics để vẽ. */
    public static FontMetrics metrics(Font font) {
        return MEASURE.getFontMetrics(font);
    }
}
