package com.magictype.model;

import java.awt.Color;

/**
 * Thông tin một chiêu: chuỗi phải gõ, tên hiển thị, mô tả và màu.
 */
public class Spell {
    public final SpellType type;
    /** Chuỗi phải gõ (không dấu). */
    public final String text;
    /** Tên hiển thị tiếng Việt. */
    public final String name;
    public final String meaning;
    public final Color color;

    public Spell(SpellType type, String text, String name, String meaning, Color color) {
        this.type = type;
        this.text = text;
        this.name = name;
        this.meaning = meaning;
        this.color = color;
    }
}
