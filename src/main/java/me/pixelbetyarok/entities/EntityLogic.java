package me.pixelbetyarok.entities;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.entities.animal.Group;
import me.pixelbetyarok.util.WeightedAStarPathfinder;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

/**
 * Abstract class representing the basic logic for all entities in the game.
 * It handles position, movement, sight, and basic interactions.
 */
public abstract class EntityLogic implements Serializable {
    // region fields
    protected Point position;
    protected ArrayList<Point> pathToTarget;
    protected Point target;
    protected double posX;
    protected double posY;
    protected int sightRange;
    protected double baseSpeed;
    protected double rotation = Math.random();
    protected transient Pane view;
    protected boolean isAlive;
    protected Point lastTile;
    protected HashSet<EntityLogic> inSight;
    // endregion

    // region constructor
    public EntityLogic() {}

    /**
     * Constructs an EntityLogic instance at a given position.
     * Initializes its properties, sets a random initial target, and creates its view.
     *
     * @param position The initial position of the entity.
     */
    public EntityLogic(Point position) {
        this.position = position;
        Engine.getInstance().getMap().getTile(position).addEntity(this);
        this.posX = position.getX() * Tile.SIZE;
        this.posY = position.getY() * Tile.SIZE;
        this.pathToTarget = new ArrayList<>();
        this.baseSpeed = 1;
        this.sightRange = 2;
        this.isAlive = true;
        this.target = null;
        Random rand = new Random();
        setTarget(new Point(rand.nextInt(Engine.MAP_WIDTH), rand.nextInt(Engine.MAP_HEIGHT)));
        lastTile = new Point(0, 0);
        createView();
    }
    // endregion

    // region functions
    protected abstract Image getImage();
    protected abstract int getSize();

    /**
     * Creates the visual representation (Pane) for the entity.
     * Sets up an ImageView with the entity's image and size.
     */
    public void createView() {
        view = new Pane();
        ImageView imageView = new ImageView(getImage());
        imageView.setFitWidth(getSize());
        imageView.setFitHeight(getSize());
        imageView.setPreserveRatio(true);
        view.getChildren().add(imageView);
    }

    /**
     * Calculates the distance to another entity.
     *
     * @param other The other entity.
     * @return The distance between this entity and the other entity.
     */
    public double distanceTo(EntityLogic other) {
        double distance = 0;
        double dx = this.posX - other.posX;
        double dy = this.posY - other.posY;
        distance = Math.sqrt(dx * dx + dy * dy);
        return distance;
    }

    public Pane getView() {
        return view;
    }

    /**
     * Called on each game update tick.
     * Updates the entity's sight and moves the entity.
     *
     * @param tpf Time per frame, used for frame-rate independent movement.
     * @return True if the entity has reached its target, false otherwise.
     */
    public boolean onUpdate(double tpf) {
        see(sightRange + Engine.getInstance().getMap().getTile(position).getViewRange());
        return move(tpf);
    }

    /**
     * Updates the entity's set of seen entities within a given radius.
     * Also handles interactions with tiles in sight.
     *
     * @param radius The sight radius.
     */
    protected void see(int radius) {
        HashSet<EntityLogic> seenEntities = new HashSet<>();
        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                if (x + position.getX() >= 0 && y + position.getY() >= 0 && x + position.getX() < Engine.MAP_WIDTH && y + position.getY() < Engine.MAP_HEIGHT) {
                    Tile tile = Engine.getInstance().getMap().getTile(new Point(x + position.getX(), y + position.getY()));
                    seenEntities.addAll(tile.getEntities());
                    handleTile(tile);
                }
            }
        }
        seenEntities.remove(this);
        handleSeenEntities(seenEntities);
        inSight = seenEntities;
    }

    public void setTarget(Point target) {
        if (this.target == target) return;

        ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
        this.target = target;
        this.pathToTarget = findPathTo(target);
    }

    public void handleTile(Tile tile) {}

    public void handleSeenEntities(HashSet<EntityLogic> seenEntities) {}

    /**
     * Finds a path to the given target point using A* pathfinding.
     *
     * @param target The target point.
     * @return An ArrayList of points representing the path, or an empty list if no path is found.
     */
    protected ArrayList<Point> findPathTo(Point target) {
        ArrayList<ArrayList<Tile>> tiles = Engine.getInstance().getMap().getTiles();
        WeightedAStarPathfinder pathfinder = new WeightedAStarPathfinder(tiles);

        List<Point> result = pathfinder.findPath(
                position.getX(),
                position.getY(),
                target.getX(),
                target.getY()
        );

        return new ArrayList<>(result);
    }

    /**
     * Moves the entity along its calculated path.
     * Updates the entity's position, rotation, and view translation.
     *
     * @param tpf Time per frame, for frame-rate independent movement.
     * @return True if the entity has reached the end of its path, false otherwise.
     */
    protected boolean move(double tpf) {
        if (pathToTarget != null && !pathToTarget.isEmpty()) {
            Point next = pathToTarget.getFirst();

            double targetX = next.getX() * Tile.SIZE;
            double targetY = next.getY() * Tile.SIZE;

            double dx = targetX - posX;
            double dy = targetY - posY;
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance < 2.0) {
                posX = targetX;
                posY = targetY;
                position.setX((int) (posX / Tile.SIZE)); // tile X
                position.setY((int) (posY / Tile.SIZE)); // tile Y
                pathToTarget.removeFirst();
                return pathToTarget.isEmpty();
            }

            int tileX = (int) (posX / Tile.SIZE);
            int tileY = (int) (posY / Tile.SIZE);
            if (lastTile.getX() != tileX || lastTile.getY() != tileY) {
                Engine.getInstance().getMap().getTile(new Point(lastTile.getX(), lastTile.getY())).removeEntity(this);
                lastTile.setX(tileX);
                lastTile.setY(tileY);
                Engine.getInstance().getMap().getTile(new Point(lastTile.getX(), lastTile.getY())).addEntity(this);

            }
            Tile currentTile = Engine.getInstance().getMap().getTiles().get(tileY).get(tileX);

            boolean isDiagonal = dx != 0 && dy != 0;
            double diagonalFactor = isDiagonal ? 1 / Math.sqrt(2) : 1.0;

            double moveX = (dx / distance) * baseSpeed * tpf * 50 * diagonalFactor *
                    currentTile.getMovementSpeed() *
                    Engine.getInstance().getGameSpeed().getModifier();

            double moveY = (dy / distance) * baseSpeed * tpf * 50 * diagonalFactor *
                    currentTile.getMovementSpeed() *
                    Engine.getInstance().getGameSpeed().getModifier();

            moveX = Math.signum(dx) * Math.min(Math.abs(moveX), Math.abs(dx));
            moveY = Math.signum(dy) * Math.min(Math.abs(moveY), Math.abs(dy));
            posX += moveX;
            posY += moveY;

            position.setX((int) (posX / Tile.SIZE));
            position.setY((int) (posY / Tile.SIZE));
            view.setTranslateX(posX);
            view.setTranslateY(posY);
            rotation = Math.toDegrees(Math.atan2(dy, dx)) - 90;
            view.setRotate(rotation);
            return false;
        }

        return true;
    }

    public Point getTilePosition() {
        return new Point(position.getX(), position.getY());
    }

    // endregion
    public Group getGroup() { throw new UnsupportedOperationException("Not implemented"); }

    /**
     * Marks the entity as not alive.
     * This typically leads to its removal from the game.
     */
    public void die() {
        this.isAlive = false;
    }

    /**
     * Handles the needs of the entity (e.g., hunger, thirst).
     * Throws UnsupportedOperationException if not implemented by a subclass.
     *
     * @return True if needs were handled, false otherwise.
     * @throws UnsupportedOperationException if the entity does not have needs to handle.
     */
    public boolean handleNeeds() { throw new UnsupportedOperationException("Not implemented"); }

    /**
     * Increases the age of the entity.
     * Throws UnsupportedOperationException if not implemented by a subclass.
     *
     * @return True if aging was successful or has an effect, false otherwise.
     * @throws UnsupportedOperationException if the entity does not support aging.
     */
    public boolean increaseAge() { throw new UnsupportedOperationException("Not implemented"); }

    public boolean isAlive() { return isAlive; }

    //getters and setters

    public Point getPosition() { return position; }

    //end getters and setters
}