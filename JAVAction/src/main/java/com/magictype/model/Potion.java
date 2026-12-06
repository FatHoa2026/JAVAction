package com.magictype.model;

/**
 * Bong bóng chiêu thức bay ngang trời. Gõ tên chiêu để dùng.
 */
public class Potion extends Typable {
    public final Spell spell;
    public double x, y, baseY, vx, phase;

    public Potion(Spell spell) {
        super(spell.text);
        this.spell = spell;
    }
}
