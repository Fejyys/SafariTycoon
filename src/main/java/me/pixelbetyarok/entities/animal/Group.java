package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.util.SetStack;
import me.pixelbetyarok.world.Point;

import java.util.ArrayList;
import java.util.Random;

public class Group {
    // region fields
    private Point center;
    private final ArrayList<Animal> animals;
    private final SetStack<Point> foodMemory;
    private final SetStack<Point> waterMemory;
    private Decision currentAction;
    private int radius;
    private double resttime;
    // endregion

    // region Constructor
    public Group(Animal animal) {
        this.animals = new ArrayList<>();
        this.addAnimal(animal);
        this.foodMemory = new SetStack<>();
        this.waterMemory = new SetStack<>();
        this.currentAction = Decision.WANDER;
        addDecision(Decision.WANDER);
        this.center = animal.getPosition();
        this.radius = 10;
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


    public void onUpdate(double tpf)
    {
        if(currentAction == Decision.REST && resttime > 0)
        {
            resttime -= tpf * Engine.getInstance().getGameSpeed().getModifier();
            if(resttime <= 0)
            {
                currentAction = Decision.WANDER;
                act(currentAction);
            }
        }
        if(moveInGroup(tpf))
        {
            switch(currentAction)
            {
                case WANDER:
                    act(Decision.WANDER);
                    break;
                case FLEE:

                    //if(safe) addDecision(Decision.REST);
                    break;
                    // check if necessary to still flee, if not then continue with next in decisions
                case HUNGER:
                    boolean full = true;
                    for(Animal animal : animals)
                    {
                        full = full && animal.eat(tpf);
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
                        full = full && animal.drink(tpf);
                    }
                    if(full)
                    {
                        currentAction = Decision.WANDER;
                        addDecision(Decision.REST);
                    }
                    break;
                case HUNT:
                    // check if they reached the target, or if they need to continue chase
            }
        }
    }
    private boolean moveInGroup(double tpf) {
        if(resttime > 0 && currentAction == Decision.REST) { resttime -= tpf; return false;}
        boolean arrived = true;
        for(Animal animal : animals)
        {
            arrived = arrived && animal.onUpdate(tpf);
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
    // endregion

    public void addDecision(Decision decision)
    {

        if(currentAction.getPriority() > decision.getPriority())
        {
            currentAction = decision;
            act(currentAction);
            System.out.println(center);
        }


    }
    public void act(Decision decision)
    {
        switch(decision){
            case WANDER ->
            {
                Random rand = new Random();
                int x = rand.nextInt(Engine.MAP_WIDTH);
                int y = rand.nextInt(Engine.MAP_HEIGHT);
                center = new Point(x,y);
                for (Animal animal : animals)
                {
                    animal.setTarget(center);
                }
            }
            case FLEE ->
            {
                // TODO: Implement vision, then implement running away based on vision.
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
                resttime = 20;
            }
        }
    }
    public Decision getCurrentAction()
    {
        return currentAction;
    }
}
