package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

/**
 * Represents a hyena, a carnivorous animal in the simulation.
 * Hyenas have specific behaviors and characteristics as carnivores.
 */
public class Hyena extends Carnivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    /**
     * Constructs a Hyena at the specified position.
     *
     * @param position the initial position of the hyena
     */
    public Hyena(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // TODO: Add functions
    // endregion

    // endregion
    public static Class<? extends Carnivore> fromString(String string) {
        if (string.equals("hyena")) {
            return Hyena.class;
        }
        return null;
    }

    // region Getters and Setters
    public int getMaxAge() {
        return 12;
    }

    public static Image IMAGE;

    static {
        try {
            IMAGE = new Image(
                    Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/carnivore/Hyena.png"))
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
        return 40;
    }

    @Override
    protected int getSellPrice() {
        return 60;
    }
    // endregion

}
