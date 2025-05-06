package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Zebra extends Herbivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Zebra(Point position) {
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
        return 30;
    }

    private static final Image IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/herbivore/Zebra.png")).toString());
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
        return 50;
    }
    // endregion
    
}
