package me.pixelbetyarok.entities.animal;


import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.interfaces.Purchasable;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;

public abstract class Animal extends EntityLogic implements Purchasable {
    // region fields
    protected int age;
    protected int maxAge;
    protected int hunger;
    protected int thirst;
    protected Group group;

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
    }
    // endregion

    // region functions

    @Override
    public void onUpdate(double tpf) {
        move(tpf);
        checkAndRememberSurroundings();
    }

    public void checkAndRememberSurroundings() {
        checkForWater();
    }

    protected void checkForWater() {
        int tileX = position.getX() / 64;
        int tileY = position.getY() / 64;
        Point pos = getPosition();
        ArrayList<ArrayList<Tile>> map = Engine.getInstance().getMap().getTiles();
        int width = map.size();
        int height = map.getFirst().size();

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
        int width = map.size();              // expected to be 32
        int height = map.get(0).size();      // expected to be 18

        return x >= 0 && x < width && y >= 0 && y < height;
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

    public Point getPosition() {
        return position;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public Group getGroup() {
        return group;
    }

    // TODO: Add getters and setters
    // endregion
}
