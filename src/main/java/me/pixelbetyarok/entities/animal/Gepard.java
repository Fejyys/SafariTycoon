package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Gepard extends Carnivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Gepard(Point position) {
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

    public static Class<? extends Carnivore> fromString(String string)
    {
        if(string.equals("gepard"))
        {
        return Gepard.class;
        }
        return null;
    }
    @Override
    public void sell() {
        // TODO: implement sell
    }


    // endregion

    // region Getters and Setters
    public int getMaxAge()
    {
        return 10;
    }

    private static final Image IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/carnivore/Gepard.png")).toString());
    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 44;
    }
    @Override
    protected int getSellPrice()
    {
        return 50;
    }
    // endregion
    
}
