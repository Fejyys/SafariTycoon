package me.pixelbetyarok.core;

public enum GameSpeed {
    PAUSE,
    HOUR,
    DAY,
    WEEK;

    public double getModifier() {
        return switch (this) {
            case PAUSE -> 0.0;
            case HOUR -> 1.0;
            case DAY -> 2.0;
            case WEEK -> 4.0;
        };
    }
}
