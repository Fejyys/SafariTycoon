package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Giraffe extends Herbivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Giraffe(Point position) {
        super(position);
        baseSpeed = 2.5;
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
        return 25;
    }

    private static final Image IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/herbivore/Giraffe.png")).toString());
    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 52;
    }

    @Override
    protected int getSellPrice()
    {
        return 60;
    }
    // endregion
    
}
