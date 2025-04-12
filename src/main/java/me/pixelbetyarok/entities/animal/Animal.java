package me.pixelbetyarok.entities.animal;


import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;

import java.util.Random;

public abstract class Animal extends EntityLogic implements Purchasable {
    // region fields
    protected int age;
    protected double hunger;
    protected double thirst;
    protected transient Group group;
    // endregion

    // region Constructor
    public Animal(Point position) {
        super(position);
        age = 0;
        baseSpeed = 1;
        hunger = 200;
        thirst = 200;
        Random rand = new Random();
        setTarget(new Point(rand.nextInt(Engine.MAP_WIDTH),rand.nextInt(Engine.MAP_HEIGHT)));

        this.group = new Group(this);
    }

    public Animal(Point position, Animal parent) {
        super(position);
        age = 0;
        hunger = 200;
        thirst = 200;
        if (parent != null && parent.getGroup() != null) {
            this.group = parent.getGroup();
            this.group.addAnimal(this);
        } else {
            this.group = new Group(this);
        }
    }
    // endregion
    // region functions
    @Override
    public boolean handleNeeds()
    {
        System.out.println("Hunger:" + hunger + " Thirst:" + thirst);
        thirst-= Engine.getInstance().getDifficulty().getModifier()*0.66;
        hunger-=Engine.getInstance().getDifficulty().getModifier()*0.5;
        if(hunger < 100) group.addDecision(Decision.HUNGER);
        if(thirst < 100) group.addDecision(Decision.THIRST);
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
        checkAndRememberSurroundings();
        return move(tpf);
    }

    public void checkAndRememberSurroundings() {
        checkForWater();
    }

    protected void checkForWater() {
        int tileX = position.getX() / Tile.SIZE;
        int tileY = position.getY() / Tile.SIZE;
        ArrayList<ArrayList<Tile>> map = Engine.getInstance().getMap().getTiles();

        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (dx == 0 && dy == 0) continue;

                int nx = tileX + dx;
                int ny = tileY + dy;

                if (isWithinBounds(nx, ny)) {
                    Tile tile = map.get(ny).get(nx);
                    Nature nature = tile.getNature();

                    if (nature == Nature.WATER) {
                        group.rememberWater(new Point(nx, ny));
                    }
                }
            }
        }
    }
    protected boolean isWithinBounds(int x, int y) {
        ArrayList<ArrayList<Tile>> map = Engine.getInstance().getMap().getTiles();
        int height = map.size();
        int width = map.getFirst().size();

        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public void rest() {
        // TODO: Implement rest
    }

    public boolean eat(double tpf) { return false;}
    public boolean drink(double tpf)
    {
        if(thirst >= 200)
        {
            thirst = 200;
            return true;
        }
        if(Engine.getInstance().getMap().getTile(target).getNature() != Nature.WATER)
        {
            group.act(Decision.THIRST); //If the last known water spot was edited out, look for second.
            return false;
        }
        thirst += 6*tpf*Engine.getInstance().getGameSpeed().getModifier();
        return false;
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

    @Override
    public Group getGroup() {
        return group;
    }

    public void removeGroup() {
        group = new Group(this);
    }

    // TODO: Add getters and setters
    // endregion
}
