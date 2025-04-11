package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

public class Elephant extends Herbivore {
    // region fields
    // endregion

    // region Constructor
    public Elephant(Point position) {
        super(position);
        baseSpeed = 3.0;
        setTarget(new Point(8,8));
    }
    // endregion

    // region functions
    // endregion
    
    // region Purchasable
    @Override
    public void buy() {
        // TODO: implement buy
    }

    @Override
    public void sell() {
        // TODO: implement sell
    }
    // endregion

    // region Getters and Setters
    // TODO: Add getters and setters
    // endregion
    
}
