package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Stack;

public class Group {
    // region fields
    private Point center;
    private final ArrayList<Animal> animals;
    private final Stack<Point> foodMemory;
    private final Stack<Point> waterMemory;
    private int radius;
    // endregion

    // region Constructor
    public Group(Animal animal) {
        this.animals = new ArrayList<>();
        this.addAnimal(animal);
        this.foodMemory = new Stack<>();
        this.waterMemory = new Stack<>();
        this.center = animal.getPosition();
        this.radius = 0;
    }
    // endregion

    // region Functions
    public void addAnimal(Animal animal) {
        if (!animals.contains(animal)) {
            animals.add(animal);
            animal.setGroup(this);
            radius += 1;
        }
    }

    public void removeAnimal(Animal animal) {
        animals.remove(animal);
        animal.removeGroup();
        radius -= 1;
    }

    private void moveInGroup() {
        // TODO: Implement moveInGroup
    }
    // endregion

    // region Getters and Setters
    public Point getCenter() {
        return center;
    }

    public void setCenter(Point center) {
        this.center = center;
    }

    public ArrayList<Animal> getAnimals() {
        return animals;
    }

    public void rememberWater(Point tile) {
        waterMemory.add(tile);
    }

    public void rememberFood(Point tile) {
        foodMemory.add(tile);
    }
    // endregion
}
