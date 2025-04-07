package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

public abstract class Herbivore extends Animal {

    // region fields
    // endregion

    public Herbivore(Point position) {
        super(position);
    }
    // region functions
    private void eat(Tile tile) {
        // TODO: implement eat
    }
    // endregion
}
