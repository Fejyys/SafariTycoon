package me.pixelbetyarok.util;

public enum Decision
{
    FLEE(1),
    HUNT(2),
    HUNGER(2),
    THIRST(2),
    REST(3),
    WANDER(4);

    private final int priority;

    Decision(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }
}
