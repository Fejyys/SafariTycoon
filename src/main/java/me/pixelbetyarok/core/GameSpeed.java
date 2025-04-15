package me.pixelbetyarok.core;

import java.io.Serializable;

public enum GameSpeed implements Serializable {
    PAUSE(0.0),
    HOUR( 1.0),
    DAY(3.0),
    WEEK(10.0);

    private final double modifier;

    GameSpeed(double modifier) {
        this.modifier = modifier;
    }


    public double getModifier() {
        return modifier;
    }
}
