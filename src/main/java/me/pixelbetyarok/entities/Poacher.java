package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Animal;
import me.pixelbetyarok.world.Point;

import java.util.HashSet;
import java.util.Objects;

/**
 * Represents a poacher in the simulation.
 * Poachers target animals and can be captured by rangers.
 */
public class Poacher extends EntityLogic {
    // region fields
    private double timeUntilInvisible;
    private Animal target;
    private double aimTime;
    // TODO: Add fields
    // endregion

    /**
     * Constructs a Poacher at the specified position.
     *
     * @param position the initial position of the poacher
     */
    public Poacher(Point position) {
        super(position);
        sightRange = 2;
        view.setVisible(false);
        baseSpeed = 1.5;
    }

    // endregion

    // region functions

    /**
     * Handles the death (or removal) of the poacher.
     * Called when a ranger catches the poacher.
     */
    public void die() {
        super.die();
        Engine.getInstance().removePoacher(this);
        Engine.getInstance().despawn(this);
    }

    /**
     * Handles interactions with entities that the poacher sees.
     * This is where poachers spot potential animal targets.
     *
     * @param seenEntities the set of entities visible to the poacher
     */
    @Override
    public void handleSeenEntities(HashSet<EntityLogic> seenEntities) {
        super.handleSeenEntities(seenEntities);
        if (this.target != null && aimTime < 0 && seenEntities.contains(this.target)) {
            this.target.die();
            this.target = null;
        } else if (!seenEntities.contains(this.target)) {
            this.target = null;
        }
        for (EntityLogic entity : seenEntities) {
            if (this.target == null && entity instanceof Animal) {
                target = (Animal) entity;
                aimTime = 3;
            }

        }
    }

    /**
     * Handles the event when the poacher is seen by a ranger.
     * Resets the poacher's timer to become invisible.
     */
    public void seen() {
        getView().setVisible(true);
        timeUntilInvisible = 5;

    }

    /**
     * Updates the poacher's state, including aiming at targets, becoming invisible, and movement.
     *
     * @param tpf time per frame, used for frame-rate independent behavior
     * @return true if the update was successful, false otherwise
     */
    @Override
    public boolean onUpdate(double tpf) {
        if (super.onUpdate(tpf)) {
            setTarget(Point.randPoint());
        }
        timeUntilInvisible -= tpf * Engine.getInstance().getGameSpeed().getModifier();
        if (timeUntilInvisible <= 0) {
            getView().setVisible(false);
        }
        aimTime -= tpf * Engine.getInstance().getGameSpeed().getModifier();
        return false;
    }
    // endregion

    // region Getters and Setters
    public static Image IMAGE; // Made public and non-final
    static {
        try {
            IMAGE = new Image(Objects.requireNonNull(Poacher.class.getResource("/assets/graphics/humans/Poacher.png"))
                    .toString());
        } catch (RuntimeException e) {
            if (e.getMessage() != null && (e.getMessage().contains("Internal graphics not initialized yet")
                    || e.getMessage().contains("Toolkit not initialized"))) {
                IMAGE = null;
            } else {
                throw e;
            }
        } catch (NoClassDefFoundError e) {
            // JavaFX classes not found, set image to null
            IMAGE = null;
        } catch (ExceptionInInitializerError e) {
            // Error during JavaFX static initialization, set image to null
            IMAGE = null;
        }
    }

    @Override
    protected Image getImage() {
        return IMAGE;
    }

    @Override
    protected int getSize() {
        return 32;
    }
    // endregion
}
