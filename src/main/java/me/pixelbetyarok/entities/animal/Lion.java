package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Lion extends Carnivore {

    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Lion(Point position) {
        super(position);
    }
    // endregion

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

    public static Class<? extends Carnivore> fromString(String string)
    {
        if(string.equals("lion"))
        {
            return Lion.class;
        }
        return null;
    }
    // endregion


    // region Getters and Setters
    public int getMaxAge()
    {
        return 15;
    }

    private static final Image IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/carnivore/Lion.png")).toString());
    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 48;
    }

    @Override
    protected int getSellPrice()
    {
        return 75;
    }
    // endregion
    
}
