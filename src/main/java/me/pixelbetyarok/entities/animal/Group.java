package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.world.Point;

import java.util.ArrayList;
import java.util.HashSet;

public class Group {
    // region fields
    private Point center;
    private final ArrayList<Animal> animals;
    private final HashSet<Point> foodMemory;
    private final HashSet<Point> waterMemory;
    private int radius;
    // endregion

    // region Constructor
    public Group(Animal animal) {
        this.animals = new ArrayList<>();
        this.addAnimal(animal);
        this.foodMemory = new HashSet<>();
        this.waterMemory = new HashSet<>();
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
        radius -= 1;
    }

    private void moveInGroup() {
        // TODO: Implement moveInGroup
    }

    public Point getNearestWater(Point from) {
        Point nearest = null;
        double bestDistance = Double.MAX_VALUE;

        for (Point p : waterMemory) {
            double dist = from.distanceTo(p); // use your Point's distance method
            if (dist < bestDistance) {
                bestDistance = dist;
                nearest = p;
            }
        }

        return nearest;
    }

    public Point getNearestFood(Point from) {
        Point nearest = null;
        double bestDistance = Double.MAX_VALUE;

        for (Point p : foodMemory) {
            double dist = from.distanceTo(p);
            if (dist < bestDistance) {
                bestDistance = dist;
                nearest = p;
            }
        }

        return nearest;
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
        System.out.println(waterMemory);
    }

    public void rememberFood(Point tile) {
        foodMemory.add(tile);
        System.out.println(foodMemory);
    }
    // endregion
}
