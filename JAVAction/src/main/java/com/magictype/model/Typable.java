package com.magictype.model;

/**
 * Bất cứ thứ gì có thể gõ để kích hoạt: bóng bay hoặc lọ phép.
 */
public abstract class Typable {
    public final String text;
    /** Số ký tự đã khớp. */
    public int typed = 0;
    /** Số phím liên tiếp không làm từ này tiến thêm. */
    public int idle = 0;

    protected Typable(String text) { this.text = text; }

    public void resetProgress() { typed = 0; idle = 0; }
}
