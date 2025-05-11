package me.pixelbetyarok.core;

import java.io.Serializable;

public enum Difficulty implements Serializable {
    EASY(2),
    MEDIUM(3),
    HARD(4);

    private final int modifier;

    Difficulty(int modifier) {
        this.modifier = modifier;
    }

    public int getModifier() {
        return modifier;
    }
}
