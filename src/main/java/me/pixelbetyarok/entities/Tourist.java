package me.pixelbetyarok.entities;

import me.pixelbetyarok.world.Point;

public class Tourist extends EntityLogic {
    // region fields
    private int satisfaction;
    // endregion

    // region Constructor
    public Tourist(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // TODO: Add functions
    // endregion


    // region Serializable
    @Override
    public String serialize() {
        return "Tourist"; // TODO: Implement serialize
    }

    @Override
    public void deserialize(String data) {
        // TODO: Implement deserialize
    }

    @Override
    public void update(double tpf) {

    }
    // endregion

    // region Getters and Setters
    // TODO: Add Getters and Setters
    // endregion
}
