package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

/**
 * Represents a lion, a carnivorous animal in the simulation.
 * Lions have specific behaviors and characteristics as carnivores.
 */
public class Lion extends Carnivore {

    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    /**
     * Constructs a Lion at the specified position.
     *
     * @param position the initial position of the lion
     */
    public Lion(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // endregion

    public static Class<? extends Carnivore> fromString(String string) {
        if (string.equals("lion")) {
            return Lion.class;
        }
        return null;
    }
    // endregion

    // region Getters and Setters
    public int getMaxAge() {
        return 15;
    }

    public static Image IMAGE;

    static {
        try {
            IMAGE = new Image(
                    Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/carnivore/Lion.png"))
                            .toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {
            IMAGE = null;
        }
    }

    @Override
    protected Image getImage() {
        return IMAGE;
    }

    @Override
    protected int getSize() {
        return 48;
    }

    @Override
    protected int getSellPrice() {
        return 75;
    }
    // endregion

}
