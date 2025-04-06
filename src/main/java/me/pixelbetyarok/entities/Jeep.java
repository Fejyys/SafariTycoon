package me.pixelbetyarok.entities;

import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.interfaces.Serializable;
import me.pixelbetyarok.world.Point;

public class Jeep extends EntityLogic implements Serializable, Purchasable {
    // region fields
    private int passengers;
    private int maxPassengers;

    public Jeep(Point position) {
        super(position);
    }

    // endregion

    // region Constructor
    // endregion

    // region functions
    private void moveToEntrance() {
        // TODO: Implement moveToEntrance
    }

    private void moveToExit() {
        // TODO: Implement moveToExit
    }
    // endregion

    // region Serializable
    @Override
    public String serialize() {
        return "Jeep"; // TODO: Implement serialize
    }

    @Override
    public void deserialize(String data) {
        // TODO: Implement deserialize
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

    @Override
    public void update(double tpf) {

    }
    // endregion

    // region Getters and Setters
    // TODO: Add getters and setters
    // endregion    
}
