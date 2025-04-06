package me.pixelbetyarok.entities.animal;


import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Point;

public abstract class Animal extends EntityLogic implements Purchasable {
    // region fields
    private int age;
    private int maxAge;
    private int hunger;
    private int thirst;
    private Group group;
    private Point location;

    // endregion

    // region Constructor
    public Animal(Point position) {
        super(position);
    }
    // endregion

    // region functions
    public void move() {
        // TODO: Implement move
    }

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
