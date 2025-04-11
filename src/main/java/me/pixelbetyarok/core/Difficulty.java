package me.pixelbetyarok.core;

public enum Difficulty {
    EASY,
    MEDIUM,
    HARD;

public double getModifier() {
    return switch (this) {
        case EASY -> 1.0;
        case MEDIUM -> 1.5;
        case HARD -> 2.0;
    };
}
public static Difficulty fromString(String string) {
    return switch (string) {
        case "EASY" -> EASY;
        case "MEDIUM" -> MEDIUM;
        case "HARD" -> HARD;
        default -> throw new IllegalArgumentException("Invalid difficulty: " + string);
    };
}
}
