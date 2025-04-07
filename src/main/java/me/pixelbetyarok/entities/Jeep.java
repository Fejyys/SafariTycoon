package me.pixelbetyarok.entities;

import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Point;

public class Jeep extends EntityLogic implements Purchasable {
    // region fields
    private int passengers;
    private int maxPassengers;
    // endregion

    // region Constructor
    public Jeep(Point position) {
        super(position);
    }
    // endregion

    // region functions
    private void moveToEntrance() {
        // TODO: Implement moveToEntrance
    }

    private void moveToExit() {
        // TODO: Implement moveToExit
    }

    @Override
    public void update(double tpf) {

    }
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
