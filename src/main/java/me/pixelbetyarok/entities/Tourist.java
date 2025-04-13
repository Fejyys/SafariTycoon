package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Animal;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.util.ClassSet;
import me.pixelbetyarok.world.Point;

import java.util.HashSet;
import java.util.Objects;

public class Tourist {
    // region fields
    private double satisfaction;
    private transient Jeep jeep;
    private HashSet<EntityLogic> uniqueAnimals;
    private ClassSet<EntityLogic> animalTypes;
    // endregion

    // region Constructor
    public Tourist() {
        super();
        satisfaction = 25;
        uniqueAnimals = new HashSet<>();
        animalTypes = new ClassSet<>();
        jeep = null;
    }
    public void onUpdate(double tpf)
    {
        if(jeep == null) satisfaction-=tpf*Engine.getInstance().getDifficulty().getModifier();
    }

    public void setJeep(Jeep jeep)
    {
        this.jeep = jeep;
    }
    // endregion


    public void addAnimal(EntityLogic animal)
    {
        animalTypes.add(animal);
        uniqueAnimals.add(animal);
    }
    // region functions
    public void handleSatisfaction()
    {
        satisfaction += uniqueAnimals.size();
        satisfaction += 5*animalTypes.size();
        if(satisfaction>100) satisfaction=100;
        if(satisfaction<0) satisfaction=0;
        if(satisfaction > 90) Engine.getInstance().getMoney().changeMoney(25);
    }
    // endregion

    // region Getters and Setters
    // endregion
}
