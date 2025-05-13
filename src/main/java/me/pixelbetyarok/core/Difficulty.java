package me.pixelbetyarok.core;

/**
 * Represents the difficulty levels available in the game.
 * Each difficulty has a modifier that affects various game mechanics
 * such as animal needs depletion rates and starting money.
 */
public enum Difficulty {
    EASY(2),
    MEDIUM(3),
    HARD(4);

    private final int modifier;

    /**
     * Constructs a Difficulty enum with the specified modifier.
     *
     * @param modifier The difficulty modifier value that affects game mechanics
     */
    Difficulty(int modifier) {
        this.modifier = modifier;
    }

    public int getModifier() {
        return modifier;
    }
}
