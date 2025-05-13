package me.pixelbetyarok.entities.animal;


import javafx.scene.input.MouseEvent;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.HashSet;
import java.util.Random;

/**
 * Abstract base class for all animal entities in the simulation.
 * Handles common animal behaviors like aging, hunger, thirst, and group dynamics.
 */
public abstract class Animal extends EntityLogic {
    // region fields
    protected int age;
    protected double hunger;
    protected double thirst;
    protected static double maxNeeds = 400;
    protected Group group;
    // endregion

    // region Constructor

    /**
     * Constructs a new Animal at the specified position.
     * Initializes the animal with full hunger and thirst, and creates a new group for it.
     *
     * @param position The initial position of the animal
     */
    public Animal(Point position) {
        super(position);
        age = 0;
        baseSpeed = 2;
        hunger = maxNeeds;
        thirst = maxNeeds;

        this.group = new Group(this);
        this.group.act(Decision.WANDER);
    }

    /**
     * Constructs a new Animal with a parent at the specified position.
     * If the parent has a group, adds the new animal to that group.
     *
     * @param position The initial position of the animal
     * @param parent The parent animal, or null if none exists
     */
    public Animal(Point position, Animal parent) {
        super(position);
        age = 0;
        baseSpeed = 2;
        hunger = maxNeeds;
        thirst = maxNeeds;
        if (parent != null && parent.getGroup() != null) {
            this.group = parent.getGroup();
            this.group.addAnimal(this);
        } else {
            this.group = new Group(this);
        }
    }

    /**
     * Handles the animal's interaction with a tile.
     * Remembers water sources for future reference.
     *
     * @param tile The tile to interact with
     */
    @Override
    public void handleTile(Tile tile)
    {
        if(tile.getNature() == Nature.WATER)
        {
            group.rememberWater(new Point(tile.getPosX(), tile.getPosY()));
        }

    }
    // endregion
    public abstract Decision getFoodDecision();
    // region functions

    /**
     * Manages the animal's hunger and thirst needs.
     * Decreases hunger and thirst over time based on difficulty and age.
     * Adds appropriate decisions to the group based on current need levels.
     *
     * @return false if the animal's hunger or thirst is depleted, true otherwise
     */
    @Override
    public boolean handleNeeds()
    {
        thirst-= Engine.getInstance().getDifficulty().getModifier()*1.66*((double) age /getMaxAge())/2;
        hunger-=Engine.getInstance().getDifficulty().getModifier()*1.25*((double) age /getMaxAge())/2;
        if(hunger < 300) group.addDecision(getFoodDecision());
        if(thirst < 250) group.addDecision(Decision.THIRST);
        return !(thirst <= 0) && !(hunger <= 0);
    }

    /**
     * Increases the animal's age and checks if it should die of old age.
     * The probability of death increases the older the animal gets beyond its maximum age.
     *
     * @return false if the animal should die of old age, true otherwise
     */
    @Override
    public boolean increaseAge()
    {
        age++;
        if(age >= getMaxAge())
        {
            int difference = age-getMaxAge();
            Random rand = new Random();
            int random = rand.nextInt(0,25);
            return difference > random;
        }
        return true;
    }

    protected abstract int getMaxAge();

    @Override
    public boolean onUpdate(double tpf) {
        return super.onUpdate(tpf);
    }

    /**
     * Handles entities that the animal can see.
     * Processes opposing entities and merges with animals of the same type.
     *
     * @param entities Set of entities visible to this animal
     */
    public void handleSeenEntities(HashSet<EntityLogic> entities)
    {
        for(EntityLogic entity : entities)
        {
            handleOpposing(entity);
            if(entity.getClass() == getClass())
            {
                this.group.subsumeGroup(entity.getGroup());
            }
        }
    }

    protected abstract void handleOpposing(EntityLogic entity);


    public void rest() {
        // TODO: Implement rest
    }

    public boolean eat(double tpf) { return false;}

    /**
     * Handles drinking behavior.
     * Increases thirst level when at a water source.
     *
     * @param tpf Time per frame, for frame-rate independent behavior
     * @return true if the animal has finished drinking, false otherwise
     */
    public boolean drink(double tpf)
    {
        if(thirst >= maxNeeds)
        {
            thirst = maxNeeds;
            return true;
        }
        if(Engine.getInstance().getMap().getTile(target).getNature() != Nature.WATER)
        {
            group.act(Decision.THIRST); //If the last known water spot was edited out, look for second.
            return false;
        }
        thirst += maxNeeds*tpf*Engine.getInstance().getGameSpeed().getModifier();
        return false;
    }

    // endregion
    
    // region Getters and Setters
    public int getAge() {
        return age;
    }

    /**
     * Creates the visual representation of the animal.
     * Adds a click handler for removing the animal.
     */
    public void createView()
    {
        super.createView();
        getView().addEventHandler(MouseEvent.MOUSE_CLICKED, e ->
        {
            CursorOption cursorOption = GameMenuController.getInstance().getCursorBehaviour();
            if (cursorOption == CursorOption.REMOVE) {
                this.die();
                Engine.getInstance().getMoney().changeMoney(getSellPrice());
            }
        });
    }

    protected abstract int getSellPrice();
    @Override
    public Group getGroup() {
        return group;
    }

    /**
     * Marks the animal as dead and removes it from the game.
     * Removes the entity from its tile and the game engine.
     */
    public void die()
    {
        super.die();
        Engine.getInstance().getMap().getTile(getTilePosition()).removeEntity(this);
        Engine.getInstance().addToRemovedAnimals(this);
        Engine.getInstance().despawn(this);
    }

    public void removeGroup() {
        this.group = new Group(this);
    }

    public double getHunger() {return hunger;}

    public double getThirst() {return thirst;}

    /**
     * Sets the animal's hunger to maximum.
     */
    public void fillHunger() {
        hunger = maxNeeds;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

// endregion
}
