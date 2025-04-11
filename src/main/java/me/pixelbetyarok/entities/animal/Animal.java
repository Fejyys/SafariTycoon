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

    // endregion

    // region Constructor
    public Animal(Point position) {
        super(position);
        this.group = new Group(this);
    }

    public Animal(Point position, Animal parent) {
        super(position);
        if (parent != null && parent.getGroup() != null) {
            this.group = parent.getGroup();
            this.group.addAnimal(this);
        } else {
            this.group = new Group(this);
        }
    }    // endregion

    // region functions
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

    public Point getPosition() {
        return position;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    private Group getGroup() {
        return group;
    }

    // TODO: Add getters and setters
    // endregion
}
