package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.world.Point;

import java.util.*;

public class Jeep extends EntityLogic {
    // region fields
    private ArrayList<Tourist> passengers;
    private ArrayList<Point> route;
    private final int maxPassengers = 4;
    // endregion

    // region Constructor
    public Jeep(Point position) {
        super(position);
        passengers = new ArrayList<>();
        this.sightRange = 5;
    }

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

    public void addPassenger(Tourist tourist) {
        passengers.add(tourist);
        tourist.setJeep(this);
    }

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
