package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.EntityLogic;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.util.SetStack;
import me.pixelbetyarok.world.Point;

import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Random;

public class Group implements Serializable {
    // region fields
    private Point center;
    private final ArrayList<Animal> animals;
    private final SetStack<Point> foodMemory;
    private final SetStack<Point> waterMemory;
    private Decision currentAction;
    private double radius;
    private Herbivore huntTarget;
    private Class<? extends Animal> animalType;
    private double resttime;
    private int id;
    private static int nextId = 0;
    // endregion

    // region Constructor
    public Group(Animal animal) {
        this.animals = new ArrayList<>();
        this.addAnimal(animal);
        this.animalType = animal.getClass();
        this.foodMemory = new SetStack<>();
        this.waterMemory = new SetStack<>();
        this.currentAction = Decision.WANDER;
        addDecision(Decision.WANDER);
        this.center = animal.getPosition();
        this.id = nextId++;
        this.huntTarget = null;
        this.radius = 1;
    }
    // endregion

    // region Functions
    public void addAnimal(Animal animal) {
        if (!animals.contains(animal) && animals.size() < 20)
        {
            animals.add(animal);
            animal.setGroup(this);
            radius += 0.1;
        }
    }

    public void removeAnimal(Animal animal) {
        animals.remove(animal);
        if(animals.isEmpty())
        {
            Engine.getInstance().addToRemovedGroups(this);
        }

        radius -= 0.1;
        radius = Math.max(radius, 1);
    }
    public int getId()
    {
        return id;
    }

    public String toString()
    {
        return animalType.getSimpleName() + ": " + animals + "Target: " + center + " " + currentAction;
    }
    public void subsumeGroup(Group group) {
        if(this.animals.size()+group.getAnimals().size() <= 20 && this.getId() < group.getId() && !this.animals.isEmpty())
        {

            ArrayList<Animal> animalsToRemove = new ArrayList<>(group.getAnimals());
            for(Animal animal : animalsToRemove)
            {
                group.removeAnimal(animal);
                addAnimal(animal);
            }
        Engine.getInstance().addToRemovedGroups(group);
        act(Decision.WANDER);
        }

    }

    public void onUpdate(double tpf)
    {
        System.out.println(currentAction);
        if(resttime > 0)
        {
            resttime -= tpf * Engine.getInstance().getGameSpeed().getModifier();
            return;
        }
        if(moveInGroup(tpf))
        {
            switch(currentAction)
            {
                case REST:
                case WANDER:
                    act(Decision.WANDER);
                    break;
                case FLEE:
                    currentAction = Decision.WANDER;
                    resttime = 10;
                    addDecision(Decision.WANDER);
                    break;
                case HUNGER:
                    boolean full = true;
                    for(Animal animal : animals)
                    {
                        boolean result = animal.eat(tpf);
                        full = full && result;
                    }
                    if(full)
                    {
                        currentAction = Decision.WANDER;
                        addDecision(Decision.REST);
                    }
                    break;
                case THIRST:
                    full = true;
                    for(Animal animal : animals)
                    {
                        boolean result = animal.drink(tpf);
                        full = full && result;
                    }
                    if(full)
                    {
                        currentAction = Decision.WANDER;
                        addDecision(Decision.REST);
                    }
                    break;
                case HUNT:
                    act(Decision.HUNT);
                    break;
            }
        }
    }

    public void caught(EntityLogic entity)
    {
        entity.die();
        feedGroup();
        huntTarget = null;
        currentAction = Decision.WANDER;
        addDecision(Decision.REST);
    }
    private void feedGroup()
    {
        currentAction = Decision.WANDER;
        addDecision(Decision.REST);
        for(Animal animal : animals)
        {
            animal.fillHunger();
        }

    }

    private boolean moveInGroup(double tpf) {
        boolean arrived = true;
        for(Animal animal : new ArrayList<>(animals))
        {
            boolean result = animal.onUpdate(tpf);
            arrived = arrived && result;
        }
        return arrived;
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
        waterMemory.push(tile);
    }

    public void rememberFood(Point tile) {
        foodMemory.push(tile);
    }

    public Class<? extends Animal> getAnimalType() {return animalType;}
    // endregion

    public void addDecision(Decision decision)
    {

        if(currentAction.getPriority() > decision.getPriority())
        {
            currentAction = decision;
            act(currentAction);
        }

    }
    public void act(Decision decision)
    {
        switch(decision){
            case WANDER ->
            {
                center = Point.randPoint();
                for (Animal animal : animals)
                {
                    Random rand = new Random();
                    Point target = new Point(center.getX()+(int)rand.nextDouble(-radius,radius),(center.getY()+(int)rand.nextDouble(-radius,radius)));
                    if(target.getX() > 0 && target.getY() > 0 && target.getX() < Engine.MAP_WIDTH && target.getY() < Engine.MAP_HEIGHT)
                    {
                    animal.setTarget(target);
                    }
                    else animal.setTarget(center);
                }
            }
            case FLEE ->
            {
                for(Animal animal : animals)
                {
                    Random rand = new Random();
                    double radius = 5;
                    Point target = new Point(center.getX()+(int)rand.nextDouble(-radius,radius),(center.getY()+(int)rand.nextDouble(-radius,radius)));
                    if(target.getX() > 0 && target.getY() > 0 && target.getX() < Engine.MAP_WIDTH && target.getY() < Engine.MAP_HEIGHT)
                    {
                        animal.setTarget(target);
                    }
                    else animal.setTarget(center);
                }
            }
            case HUNGER ->
            {
                Point point = foodMemory.pop();
                if(point == null)
                {
                    act(Decision.WANDER);
                    return;
                }
                for(Animal animal : animals)
                {
                    animal.setTarget(point);
                }
                center = point;
            }
            case THIRST -> {
                Point point = waterMemory.pop();
                if(point == null)
                {
                    act(Decision.WANDER);
                    return;
                }
                for(Animal animal : animals)
                {
                    animal.setTarget(point);
                }
                center = point;
            }
            case REST -> {
                Random rand = new Random();
                if(rand.nextDouble() < 0.1)
                {
                breed();
                }
                resttime = 20;
            }
            case HUNT -> {
                if(huntTarget == null)
                {
                    act(Decision.WANDER);
                    return;
                }
                else
                {
                    for(Animal animal : animals)
                    {
                        animal.setTarget(huntTarget.getTilePosition());
                    }
                }
            }
        }
    }

    public void breed()
    {
        if(animals.size() >= 2 && animals.size() < 20)
        {
            String classname = animalType.getSimpleName().toLowerCase();
            Animal animal = (Animal) Engine.getInstance().spawn(classname,center.getX(),center.getY());
            Engine.getInstance().addToRemovedGroups(animal.getGroup());
            animal.removeGroup();
            addAnimal(animal);
        }
    }


    public void designateHuntTarget(Herbivore entity)
    {
    if(huntTarget == null)
    {
        huntTarget = entity;
    }
    else
    {
        int distToEntity = 2001;
        int distToTarget = 2001;
        for(Animal animal : animals)
        {
            distToEntity = Math.min(animal.getPosition().distanceTo(entity.getPosition()),distToEntity);
            distToTarget = Math.max(animal.getPosition().distanceTo(huntTarget.getPosition()),distToTarget);
        }
        if(distToTarget > distToEntity)
        {
            huntTarget = entity;
        }
    }
    }
}
