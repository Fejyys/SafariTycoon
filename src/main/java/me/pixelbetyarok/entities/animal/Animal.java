package me.pixelbetyarok.entities.animal;


import javafx.scene.input.MouseEvent;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import javax.swing.text.html.parser.Entity;
import java.util.ArrayList;

import java.util.HashSet;
import java.util.Random;

public abstract class Animal extends EntityLogic implements Purchasable {
    // region fields
    protected int age;
    protected double hunger;
    protected double thirst;
    protected static double maxNeeds = 400;
    protected Group group;
    // endregion

    // region Constructor
    public Animal(Point position) {
        super(position);
        age = 0;
        baseSpeed = 2;
        hunger = 200;
        thirst = maxNeeds;

        this.group = new Group(this);
        this.group.act(Decision.WANDER);
    }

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
    @Override
    public boolean handleNeeds()
    {
        thirst-= Engine.getInstance().getDifficulty().getModifier()*1.66*((double) age /getMaxAge())/2;
        hunger-=Engine.getInstance().getDifficulty().getModifier()*1.25*((double) age /getMaxAge())/2;
        if(hunger < 300) group.addDecision(getFoodDecision());
        if(thirst < 250) group.addDecision(Decision.THIRST);
        return !(thirst <= 0) && !(hunger <= 0);
    }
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

    public void setGroup(Group group) {
        this.group = group;
    }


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

    public void fillHunger()
    {
        hunger = maxNeeds;
    }
    // TODO: Add getters and setters
    // endregion
}
