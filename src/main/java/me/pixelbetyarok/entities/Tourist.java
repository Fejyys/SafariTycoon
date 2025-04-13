package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Tourist {
    // region fields
    private int satisfaction;
    private transient Jeep jeep;
    // endregion

    // region Constructor
    public Tourist() {
        super();
        satisfaction = 50;
        jeep = null;
    }

    public void setJeep(Jeep jeep)
    {
        this.jeep = jeep;
    }
    // endregion

    // region functions
    // endregion

    // region Getters and Setters
    // endregion
}
