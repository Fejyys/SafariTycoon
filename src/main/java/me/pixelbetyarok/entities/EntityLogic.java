package me.pixelbetyarok.entities;

import com.almasb.fxgl.entity.Entity;
import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.interfaces.Serializable;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Collections;

public abstract class EntityLogic implements Serializable {
    // region fields
    private static final ArrayList<Point> DIRECTION = new ArrayList<>(Arrays.asList(
            new Point(0, -1),
            new Point(1, 0),
            new Point(0, 1),
            new Point(-1, 0)
    ));
    protected Point position;
    private ArrayList<Point> path;
    private Point target;

    private double baseSpeed;
    protected Entity entity;
    // endregion

    // region constructor
    public EntityLogic() {}

    public EntityLogic(Point position) {
        this.position = position;
        this.path = new ArrayList<>();
        this.target = null;
    }
    // endregion

    // region functions
    public abstract void update(double tpf);

    public void bindEntity(Entity entity) {
        this.entity = entity;
    }

    private ArrayList<Point> findPath(Point target) {
        Map map = Engine.getInstance().getMap();
        int width = map.getTiles().size();
        int height = map.getTiles().getFirst().size();

        HashSet<Point> closed = new HashSet<>();
        PriorityQueue<Node> open = new PriorityQueue<>();

        HashMap<Point, Point> cameFrom = new HashMap<>();

        Point start = position;
        Node startNode = new Node(start, 0, heuristic(start, target));
        open.add(startNode);

        while (!open.isEmpty()) {
            Node current = open.poll();

            if (current.point.equals(target)) { return reconstructPath(cameFrom, current.point); }

            closed.add(current.point);

            for (Point neighbor : getNeighbors(current.point, width, height)) {
                if (closed.contains(neighbor)) { continue; }

                if (map.getTiles().get(neighbor.getX()).get(neighbor.getY()).getNature() == Nature.WATER) { continue; }

                double dg = current.gCost + 1;
                Node neighborNode = new Node(neighbor, dg, heuristic(neighbor, target));

                if (!containsBetterNode(open, neighborNode)) {
                    cameFrom.put(neighbor, current.point);
                    open.add(neighborNode);
                }
            }
        }
        return new ArrayList<>();
    }

    private double heuristic(Point a, Point b) {
        return Math.abs(a.getX() - b.getX()) + Math.abs(a.getY() - b.getY());
    }

    private boolean containsBetterNode(PriorityQueue<Node> open, Node node) {
        for (Node n : open) {
            if (n.point.equals(node.point) && n.fCost <= node.fCost) return true;
        }
        return false;
    }

    private ArrayList<Point> getNeighbors(Point p, int width, int height) {
        ArrayList<Point> neighbors = new ArrayList<>();

        for (Point d : DIRECTION) {
            int nx = p.getX() + d.getX();
            int ny = p.getY() + d.getY();
            if (nx >= 0 && ny >= 0 && nx < width && ny < height) {
                neighbors.add(new Point(nx, ny));
            }
        }
        return neighbors;
    }

    private ArrayList<Point> reconstructPath(HashMap<Point, Point> cameFrom, Point current) {
        ArrayList<Point> path = new ArrayList<>();
        while (cameFrom.containsKey(current)) {
            path.add(current);
            current = cameFrom.get(current);
        }
        Collections.reverse(path);
        return path;
    }

    private static class Node {
        Point point;
        double gCost;
        double hCost;
        double fCost;

        Node(Point point, double gCost, double hCost) {
            this.point = point;
            this.gCost = gCost;
            this.hCost = hCost;
            this.fCost = gCost + hCost;
        }
    }

    public void setTarget(Point target) {
        this.target = target;
        this.path = findPath(target);
    }

    public void updateMovement() {
        if (path == null || path.isEmpty()) { return; }

        double dx = target.getX() - position.getX();
        double dy = target.getY() - position.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        if (distance < 0.1) {
            position.setX(target.getX());
            position.setY(target.getY());
            return;
        }

        double effectiveSpeed = baseSpeed *
                Engine.getInstance().getMap().getTiles().get(position.getX() / Tile.SIZE).get(position.getY() / Tile.SIZE).getMovementSpeed() *
                Engine.getInstance().getGameSpeed().getModifier();
        position.setX((int) (position.getX() + (dx / distance) * effectiveSpeed));
        position.setY((int) (position.getY() + (dy / distance) * effectiveSpeed));
    }
    // endregion
}
