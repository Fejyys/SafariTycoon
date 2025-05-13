package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Animal;
import me.pixelbetyarok.entities.animal.Gepard;
import me.pixelbetyarok.util.ClassSet;
import me.pixelbetyarok.world.Point;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;

/**
 * Represents a tourist in the simulation.
 * Tourists visit the park, ride in jeeps, and gain satisfaction from viewing animals.
 */
public class Tourist implements Serializable {
    // region fields
    private int satisfaction;
    private int entranceFee;
    private Jeep jeep;
    private HashSet<EntityLogic> uniqueAnimals;
    private ClassSet<EntityLogic> animalTypes;
    // endregion

    // region Constructor

    /**
     * Constructs a new Tourist with a specific entrance fee.
     * Initializes satisfaction to a base value of 25.
     *
     * @param entranceFee the entrance fee paid by the tourist
     */
    public Tourist(int entranceFee) {
        super();
        satisfaction = 25;
        this.entranceFee = entranceFee;
        uniqueAnimals = new HashSet<>();
        animalTypes = new ClassSet<>();
        jeep = null;
    }

    public void setJeep(Jeep jeep) {
        this.jeep = jeep;
    }
    // endregion

    public void addAnimal(EntityLogic animal) {
        animalTypes.add(animal);
        uniqueAnimals.add(animal);
    }

    // region functions

    /**
     * Updates the tourist's satisfaction based on various factors.
     * Called regularly to manage satisfaction levels.
     */
    public void handleSatisfaction() {
        satisfaction += uniqueAnimals.size();
        satisfaction += 5 * animalTypes.size();
        satisfaction = Math.clamp(satisfaction, 0, 100);
        Engine.getInstance().getMoney().changeMoney(entranceFee); // Charge entrance fee first
        if (satisfaction > 90)
            Engine.getInstance().getMoney().changeMoney(25); // Then add bonus if applicable
        Engine.getInstance().addToSatisfaction(satisfaction);
    }
    // endregion

    // region Getters and Setters
    // endregion
}
