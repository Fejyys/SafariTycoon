package me.pixelbetyarok.core;

import java.io.Serializable;

public enum GameSpeed implements Serializable {
    PAUSE(0.0, 0.0),
    HOUR(0.5, 0.25),
    DAY(1.0, 6.0),
    WEEK(2.0, 42.0);

    private final double modifier;
    private final double timeModifier;

    GameSpeed(double modifier, double timeModifier) {
        this.modifier = modifier;
        this.timeModifier = timeModifier;
    }

    public double getModifier() {
        return modifier;
    }

    public double getTimeModifier() {
        return timeModifier;
    }
}
