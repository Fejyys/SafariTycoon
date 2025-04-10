package me.pixelbetyarok.entities.animal;


import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Point;

import java.util.Random;

public abstract class Animal extends EntityLogic implements Purchasable {
    // region fields
    protected int age;
    protected double hunger;
    protected double thirst;
    protected Group group;
    // endregion

    // region Constructor
    public Animal(Point position)
    {
        super(position);
        age = 0;
        hunger = 200;
        thirst = 200;
    }
    // endregion

    // region functions
    @Override
    public boolean handleNeeds()
    {
        thirst-= Engine.getInstance().getDifficulty().getModifier();
        hunger-=Engine.getInstance().getDifficulty().getModifier()*1.33;
        return !(thirst <= 0) && !(hunger <= 0);
    }
    @Override
    public boolean increaseAge()
    {
        age++;
        System.out.println(age);
        if(age >= getMaxAge())
        {
            int difference = age-getMaxAge();
            Random rand = new Random();
            int random = rand.nextInt(0,25);
            return difference <= random;
        }
        return true;
    }

    protected abstract int getMaxAge();
    public void rest() {
        // TODO: Implement rest
    }

    public void drink() {
        // TODO: Implement drink
    }

    public void breed() {
        // TODO: Implement breed
    }
    // endregion
    
    // region Getters and Setters
    // TODO: choosing new Group leader based on seniority?    
    public int getAge() {
        return age;
    }

    // TODO: Add getters and setters
    // endregion
}
