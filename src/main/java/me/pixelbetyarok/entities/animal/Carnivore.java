package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.world.Point;

/**
 * Abstract base class for all carnivorous animals in the simulation.
 * Carnivores hunt herbivores as their food source.
 */
public abstract class Carnivore extends Animal {
    // region fields
    // endregion

    /**
     * Constructs a new Carnivore at the specified position.
     *
     * @param position The initial position of the carnivore
     */
    public Carnivore(Point position) {
        super(position);
    }


    // region functions
    /**
     * Handles interactions with opposing entities.
     * If the entity is a Herbivore and the carnivore is hungry, it will designate
     * it as a hunt target. If close enough, the herbivore is caught.
     *
     * @param entity The entity to interact with
     */
    @Override
    protected void handleOpposing(EntityLogic entity) {
        if(entity instanceof Herbivore && hunger < 300) {
            group.designateHuntTarget((Herbivore) entity);
            if(entity.distanceTo(this) < 6) {
                group.caught(entity);
            }
        }
    }

    @Override
    public Decision getFoodDecision() {
        return Decision.HUNT;
    }
    // endregion
}
