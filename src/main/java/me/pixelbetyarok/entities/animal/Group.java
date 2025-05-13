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

/**
 * Represents a group of animals in the simulation.
 * Groups manage collective animal behavior, memory, and decision-making.
 */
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

    /**
     * Constructs a new group with an initial animal.
     * Sets up the group's memory, decision-making systems, and unique identifier.
     *
     * @param animal the first animal in the group
     */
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

    /**
     * Adds an animal to the group if it's not already a member and the group has space.
     * Maximum group size is 20 animals.
     *
     * @param animal The animal to add to the group
     */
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

    /**
     * Merges another group into this one if there's space.
     * The group with the lower ID absorbs the one with the higher ID.
     * 
     * @param group The group to be merged into this one
     */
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

    /**
     * Updates the group's state and manages the current actions of all animals.
     * Handles rest periods, movement, and all group behaviors based on currentAction.
     *
     * @param tpf Time per frame, for frame-rate independent behavior
     */
    public void onUpdate(double tpf)
    {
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

    /**
     * Handles the successful capture of an entity during hunting.
     * Kills the entity, feeds the group, and resets the hunting state.
     *
     * @param entity The entity that was caught
     */
    public void caught(EntityLogic entity)
    {
        entity.die();
        feedGroup();
        huntTarget = null;
        currentAction = Decision.WANDER;
        addDecision(Decision.REST);
    }

    /**
     * Feeds all animals in the group, setting their hunger to maximum.
     * Resets the current action to WANDER and adds REST to the decision queue.
     */
    private void feedGroup()
    {
        currentAction = Decision.WANDER;
        addDecision(Decision.REST);
        for(Animal animal : animals)
        {
            animal.fillHunger();
        }

    }

    /**
     * Moves all animals in the group according to their individual targets.
     *
     * @param tpf Time per frame, for frame-rate independent movement
     * @return True if all animals have reached their targets, false otherwise
     */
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

    /**
     * Adds a water source location to the group's memory.
     *
     * @param tile The location of the water source
     */
    public void rememberWater(Point tile) {
        waterMemory.push(tile);
    }

    /**
     * Adds a food source location to the group's memory.
     *
     * @param tile The location of the food source
     */
    public void rememberFood(Point tile) {
        foodMemory.push(tile);
    }

    public Class<? extends Animal> getAnimalType() {return animalType;}
    // endregion

    /**
     * Adds a new decision to the group's decision-making process.
     * If the new decision has higher priority than the current one,
     * it becomes the current action.
     *
     * @param decision The new decision to consider
     */
    public void addDecision(Decision decision)
    {

        if(currentAction.getPriority() > decision.getPriority())
        {
            currentAction = decision;
            act(currentAction);
        }

    }

    /**
     * Implements the specified decision for the entire group.
     * Each decision type has its own implementation for group movement and behavior.
     *
     * @param decision The decision to implement
     */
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

    /**
     * Attempts to create a new animal of the same type as the group.
     * Requires at least 2 animals in the group and space for more.
     */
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

    /**
     * Sets a herbivore as the hunt target for the group.
     * If there's already a target, chooses the closer one.
     *
     * @param entity The herbivore to potentially target
     */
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
