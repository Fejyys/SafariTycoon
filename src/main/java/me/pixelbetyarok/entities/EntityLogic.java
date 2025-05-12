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

    public void createView() {
        view = new Pane();
        ImageView imageView = new ImageView(getImage());
        imageView.setFitWidth(getSize());
        imageView.setFitHeight(getSize());
        imageView.setPreserveRatio(true);
        view.getChildren().add(imageView);
    }


    public double distanceTo(EntityLogic other)
    {
     double distance = 0;
     double dx = this.posX - other.posX;
     double dy = this.posY - other.posY;
     distance = Math.sqrt(dx * dx + dy * dy);
     return distance;
    }
    public Pane getView() {
        return view;
    }

    public boolean onUpdate(double tpf)
    {
        see(sightRange+Engine.getInstance().getMap().getTile(position).getViewRange());
        return move(tpf);
    }

    protected void see(int radius)
    {
        HashSet<EntityLogic> seenEntities = new HashSet<>();
        for(int x = -radius; x <= radius; x++)
        {
            for(int y = -radius; y <= radius; y++)
            {
                if(x+position.getX() >= 0 && y+position.getY() >= 0 && x+position.getX() < Engine.MAP_WIDTH && y+position.getY() < Engine.MAP_HEIGHT)
                {
                    Tile tile = Engine.getInstance().getMap().getTile(new Point(x+position.getX(),y+position.getY()));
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

            double moveX = (dx / distance) * baseSpeed * tpf*50 * diagonalFactor *
                    currentTile.getMovementSpeed() *
                    Engine.getInstance().getGameSpeed().getModifier();

            double moveY = (dy / distance) * baseSpeed * tpf*50 * diagonalFactor *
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
    public Group getGroup() {throw new UnsupportedOperationException("Not implemented");}

    public void die() {this.isAlive = false;}
    public boolean handleNeeds() { throw new UnsupportedOperationException("Not implemented"); }
    public boolean increaseAge() { throw new UnsupportedOperationException("Not implemented"); }


    public boolean isAlive()
    {
        return isAlive;
    }
    //getters and setters

    public Point getPosition() { return position; }

    //end getters and setters
}