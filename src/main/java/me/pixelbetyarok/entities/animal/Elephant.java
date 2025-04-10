package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;

public class Elephant extends Herbivore {
    // region fields
    // endregion

    // region Constructor
    public Elephant(Point position) {
        super(position);
        baseSpeed = 10.0;
        setTarget(new Point(10,10));
    }
    // endregion
    public int getMaxAge()
    {
        return 25;
    }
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
