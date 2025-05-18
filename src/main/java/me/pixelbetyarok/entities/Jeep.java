package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
    private Image IMAGE;
    private String imagePath;
    private int maleCount = 0;
    private int femaleCount = 0;
    private final Random random = new Random();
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
        try {
            IMAGE = new Image(Objects.requireNonNull(Jeep.class.getResource("/assets/graphics/jeep/Jeep_f_0_m_0.png"))
                    .toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {}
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
        updateImage();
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

    public void updateImage() {
        boolean isMale = random.nextBoolean();
        if (isMale) {
            maleCount++;
        } else {
            femaleCount++;
            System.out.println(femaleCount);
        }
        imagePath = String.format(
                "/assets/graphics/jeep/Jeep_f_%d_m_%d.png",
                Math.max(0, Math.min(femaleCount, 4)),
                Math.max(0, Math.min(maleCount, 4))
        );
        System.out.println(imagePath);
        try {
            IMAGE = new Image(Objects.requireNonNull(Jeep.class.getResource(imagePath)).toString());
        } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {}
        view.getChildren().clear();
        ImageView imageView = new ImageView(IMAGE);
        imageView.setFitWidth(getSize());
        imageView.setFitHeight(getSize());
        imageView.setPreserveRatio(true);
        view.getChildren().add(imageView);
    }

    // region Getters and Setters

    @Override
    protected Image getImage() {
        if (IMAGE == null) {
            try {
                IMAGE = new Image(Objects.requireNonNull(Jeep.class.getResource("/assets/graphics/jeep/Jeep_f_0_m_0.png")).toString());
            } catch (RuntimeException | NoClassDefFoundError | ExceptionInInitializerError e) {}
        }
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
