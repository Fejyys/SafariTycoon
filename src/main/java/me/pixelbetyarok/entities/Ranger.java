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
    public boolean onUpdate(double tpf) {
    return false;
    }
    // endregion

    // region Getters and Setters
    // TODO: Add Getters and Setters
    // endregion
}
