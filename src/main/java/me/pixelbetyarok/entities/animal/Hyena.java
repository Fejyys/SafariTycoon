package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;

public class Hyena extends Carnivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Hyena(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // TODO: Add functions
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
        return 12;
    }
    // endregion
    
}
