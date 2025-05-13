package me.pixelbetyarok.entities.animal;

import com.sun.source.tree.Tree;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;

/**
 * Represents a herbivorous animal in the simulation.
 * Herbivores eat plants and have their own specific behaviors and interactions.
 */
public abstract class Herbivore extends Animal {

    // region fields
    // endregion

    /**
     * Constructs a Herbivore at the specified position.
     *
     * @param position the initial position of the herbivore
     */
    public Herbivore(Point position) {
        super(position);
    }
    // region functions
    /**
     * Updates the state of the herbivore.
     *
     * @param tpf time per frame, used for frame-rate independent movement
     * @return true if the update was successful, false otherwise
     */
    @Override
    public boolean onUpdate(double tpf) {
        return super.onUpdate(tpf);

    }

    /**
     * Handles interactions with a specific tile.
     * This allows herbivores to interact with the environment in their specific ways.
     *
     * @param tile the tile to interact with
     */
    public void handleTile(Tile tile)
    {
        super.handleTile(tile);
        if(tile.getNature() == Nature.TREE || tile.getNature() == Nature.BUSH || tile.getNature() == Nature.GRASS)
        {
            getGroup().rememberFood(new Point(tile.getPosX(), tile.getPosY()));
        }
    }

    /**
     * Handles interactions with opposing entities.
     * Implements specific behavior for how herbivores interact with other entities.
     *
     * @param entity the entity that this herbivore is interacting with
     */
    @Override
    protected void handleOpposing(EntityLogic entity) {
        if(entity instanceof Carnivore)
        {
            group.addDecision(Decision.FLEE);
        }
    }

    /**
     * Allows the herbivore to eat, consuming plant resources.
     *
     * @param tpf time per frame, used for frame-rate independent behavior
     * @return true if the herbivore successfully ate, false otherwise
     */
    @Override
    public boolean eat(double tpf) {
        if(this.hunger >= maxNeeds)
        {
            this.hunger = maxNeeds;
            return true;
        }
        if(Engine.getInstance().getMap().getTile(target).getNature() != Nature.BUSH && Engine.getInstance().getMap().getTile(target).getNature() != Nature.TREE && Engine.getInstance().getMap().getTile(target).getNature() != Nature.GRASS)
        {
            group.act(Decision.HUNGER); //If the last known food spot was edited out, look for second.
            return false;
        }
        double consumeAmount = maxNeeds*tpf*Engine.getInstance().getGameSpeed().getModifier();
        this.hunger += consumeAmount;
        Engine.getInstance().getMap().getTile(target).drainResource(consumeAmount);

        return false;
    }

    @Override
    public Decision getFoodDecision()
    {
        return Decision.HUNGER;
    }
    // endregion
}
