package me.pixelbetyarok.util;

/**
 * Represents possible decisions that animal groups can make.
 * Each decision has a priority value that determines which actions take precedence.
 * Lower priority numbers indicate higher importance actions.
 */
public enum Decision {
    FLEE(1),
    HUNT(2),
    HUNGER(2),
    THIRST(2),
    REST(3),
    WANDER(4);

    private final int priority;

    /**
     * Constructs a Decision enum with the specified priority.
     *
     * @param priority The priority level of this decision (lower number = higher priority)
     */
    Decision(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }
}
