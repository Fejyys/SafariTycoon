package me.pixelbetyarok.entities.animal;

import javafx.scene.image.Image;
import me.pixelbetyarok.world.Point;

import java.util.Objects;

/**
 * Represents a cheetah (Gepard), a carnivorous animal in the simulation.
 * Gepards have specific behaviors and characteristics as carnivores.
 */
public class Gepard extends Carnivore {
    // region fields
    // TODO: Add fields
    // endregion

    // region Constructor
    /**
     * Constructs a Gepard at the specified position.
     *
     * @param position the initial position of the gepard
     */
    public Gepard(Point position) {
        super(position);
    }
    // endregion

    // region functions
    // TODO: Add functions
    // endregion

    public static Class<? extends Carnivore> fromString(String string) {
        if (string.equals("gepard")) {
            return Gepard.class;
        }
        return null;
    }

    // region Getters and Setters
    public int getMaxAge() {
        return 10;
    }

    public static Image IMAGE;

    static {
        try {
            IMAGE = new Image(
                    Objects.requireNonNull(Gepard.class.getResource("/assets/graphics/animal/carnivore/Gepard.png"))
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
        return 44;
    }

    @Override
    protected int getSellPrice() {
        return 50;
    }
    // endregion

}
