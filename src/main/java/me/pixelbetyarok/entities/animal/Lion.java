package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;

public class Lion extends Carnivore {

    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Lion(Point position) {
        super(position);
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
    public int getMaxAge()
    {
        return 15;
    }
    // endregion
    
}
