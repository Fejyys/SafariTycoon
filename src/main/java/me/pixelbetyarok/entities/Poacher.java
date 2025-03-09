package me.pixelbetyarok.entities;

import me.pixelbetyarok.entities.animal.Animal;

public class Poacher extends Entity {
    // region fields
    private boolean visible;
    // TODO: Add fields
    // endregion

    // region Constructor
    // TODO: Add constructor
    // endregion

    // region functions
    private void hunt(Animal animal) {
        // TODO: Implement hunt
    }
    // endregion


    // region Serializable
    @Override
    public String serialize() {
        return "Poacher"; // TODO: Implement serialize
    }

    @Override
    public void deserialize(String data) {
        // TODO: Implement deserialize
    }
    // endregion
    
    // region Getters and Setters
    // endregion
}
