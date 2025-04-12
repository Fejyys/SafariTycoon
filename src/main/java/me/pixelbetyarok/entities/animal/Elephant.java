package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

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
    private static final Image IMAGE = new Image(Objects.requireNonNull(Elephant.class.getResource("/assets/graphics/animal/herbivore/Elephant.png")).toString());
    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 64;
    }
    // endregion
    
}
