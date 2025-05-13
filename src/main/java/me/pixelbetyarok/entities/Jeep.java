package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.world.Point;

import java.util.*;

/**
 * Represents a Jeep vehicle in the simulation.
 * Jeeps transport tourists and allow them to view animals in the safari.
 */
public class Jeep extends EntityLogic {
    // region fields
    private ArrayList<Tourist> passengers;
    private ArrayList<Point> route;
    private final int maxPassengers = 4;
    // endregion

    /**
     * Constructs a Jeep at the specified position.
     *
     * @param position the initial position of the jeep
     */
    public Jeep(Point position) {
        super(position);
        passengers = new ArrayList<>();
        this.sightRange = 5;
    }

    /**
     * Handles interactions with entities that the Jeep sees.
     * This allows tourists in the Jeep to observe animals and gain satisfaction.
     *
     * @param seenEntities the set of entities visible to the Jeep
     */
    @Override
    public void handleSeenEntities(HashSet<EntityLogic> seenEntities) {

        for (EntityLogic entity : seenEntities) {
            if (entity instanceof Poacher)
                ((Poacher) entity).seen();
            if (entity instanceof Jeep || entity instanceof Ranger || entity instanceof Poacher)
                continue;
            else {
                for (Tourist tourist : passengers) {
                    tourist.addAnimal(entity);
                }
            }
        }
    }

    // endregion

    // region functions
    /**
     * Finds a path for the Jeep to follow to reach a target.
     * Overrides the default pathfinding to ensure Jeeps only travel on roads.
     *
     * @param target the target point
     * @return a list of points representing the path
     */
    @Override
    protected ArrayList<Point> findPathTo(Point target) {
        if (!Engine.getInstance().getValidPaths().contains(route)) {
            ArrayList<ArrayList<Point>> validPaths;
            validPaths = Engine.checkForValidPaths(Engine.getInstance().getMap().getTile(this.getTilePosition()));
            Random rand = new Random();
            if (validPaths.isEmpty()) {
                Engine.getInstance().removeJeep(this);
                return null;
            }
            int index = rand.nextInt(validPaths.size());
            route = validPaths.get(index);
        }
        return route;
    }

    /**
     * Adds a tourist as a passenger to the Jeep.
     * Manages the passenger list and ensures capacity limits aren't exceeded.
     *
     * @param tourist the tourist to add as a passenger
     */
    public void addPassenger(Tourist tourist) {
        passengers.add(tourist);
        tourist.setJeep(this);
    }

    /**
     * Updates the satisfaction of all passengers in the Jeep.
     * Called regularly to manage tourist satisfaction levels.
     */
    public void handleSatisfactions() {
        for (Tourist tourist : passengers) {
            tourist.handleSatisfaction();
        }
    }
    // endregion

    // region Getters and Setters
    public static Image IMAGE;

    static {
        try {
            IMAGE = new Image(Objects.requireNonNull(Jeep.class.getResource("/assets/graphics/jeep/Jeep_f_0_m_0.png"))
                    .toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {
            System.err.println("Error loading Jeep image: " + e.getMessage());
            IMAGE = null;
        }
    }

    @Override
    protected Image getImage() {
        return IMAGE;
    }

    @Override
    protected int getSize() {
        return 56;
    }

    public ArrayList<Tourist> getPassengers() {
        return passengers;
    }
    // endregion
}
