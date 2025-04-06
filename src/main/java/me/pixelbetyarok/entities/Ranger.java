package me.pixelbetyarok.entities;

import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Point;

public class Ranger extends EntityLogic implements Purchasable {
    // region fields
    private int salary;
    // TODO: Add fields
    // endregion

    // region Constructor
    public Ranger(Point position) {
        super(position);
    }
    // endregion

    // region functions
    public void patrol() {
        // TODO: Implement patrol
    }

    private void leaveIfNoSalary() {
        // TODO: Implement leaveIfNoSalary
    }
    // endregion


    // region Serializable
    @Override
    public String serialize() {
        return "Ranger"; // TODO: Implement serialize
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
    // TODO: Add Getters and Setters
    // endregion
}
