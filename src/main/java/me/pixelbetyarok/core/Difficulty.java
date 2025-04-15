package me.pixelbetyarok.core;

import java.io.Serializable;

public enum Difficulty implements Serializable {
    EASY(1.0),
    MEDIUM(1.5),
    HARD(2.0);

    private final double modifier;

    Difficulty(double modifier) {
        this.modifier = modifier;
    }

    public double getModifier() {
        return modifier;
    }
}
