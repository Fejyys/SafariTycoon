package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;

public abstract class Carnivore extends Animal {
    // region fields
    // endregion

    public Carnivore(Point position) {
        super(position);
    }

    // region functions
    private void hunt(Herbivore herbivore) {
        // TODO: implement hunt
    }

    public static Class<? extends Carnivore> fromString(String string)
    {
        return null;
    };
    // endregion
}
