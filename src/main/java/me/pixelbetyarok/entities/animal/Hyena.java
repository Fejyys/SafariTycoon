package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

public class Hyena extends Carnivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    public Hyena(Point position) {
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
    public static Class<? extends Carnivore> fromString(String string)
    {
        if(string.equals("hyena"))
        {
            return Hyena.class;
        }
        return null;
    }
    // region Getters and Setters
    public int getMaxAge()
    {
        return 12;
    }

    private static final Image IMAGE = new Image(Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/carnivore/Hyena.png")).toString());
    @Override
    protected Image getImage() {
        return IMAGE;
    }
    @Override
    protected int getSize() {
        return 40;
    }

    @Override
    protected int getSellPrice()
    {
        return 60;
    }
    // endregion
    
}
