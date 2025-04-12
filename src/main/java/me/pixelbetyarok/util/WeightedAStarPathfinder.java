package me.pixelbetyarok.util;

import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;
import me.pixelbetyarok.world.Nature;

import java.util.*;

public class WeightedAStarPathfinder {
    private final ArrayList<ArrayList<Tile>> map;
    private final int width;
    private final int height;

    public WeightedAStarPathfinder(ArrayList<ArrayList<Tile>> map) {
        this.map = map;
        this.height = map.size();
        this.width = map.getFirst().size();
    }

    public List<Point> findPath(int startX, int startY, int endX, int endY) {
        PriorityQueue<Node> openSet = new PriorityQueue<>(Comparator.comparingDouble(n -> n.fCost));
        Map<String, Node> allNodes = new HashMap<>();

        Node start = new Node(startX, startY, null, 0, heuristic(startX, startY, endX, endY));
        openSet.add(start);
        allNodes.put(start.key(), start);

        while (!openSet.isEmpty()) {
            Node current = openSet.poll();

            if (current.x == endX && current.y == endY) {
                return reconstructPath(current);
            }

            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    if (dx == 0 && dy == 0) continue;

                    int nx = current.x + dx;
                    int ny = current.y + dy;

                    if (!isInBounds(nx, ny)) continue;

                    Tile neighborTile = map.get(ny).get(nx);
                    if (neighborTile.getNature() == Nature.WATER) continue;

                    double moveCost = 1.0 / neighborTile.getMovementSpeed();
                    if (dx != 0 && dy != 0) moveCost *= Math.sqrt(2); // Diagonal penalty

                    double gCost = current.gCost + moveCost;
                    String key = nx + "," + ny;

                    Node neighbor = allNodes.getOrDefault(key,
                            new Node(nx, ny, null, Double.MAX_VALUE, heuristic(nx, ny, endX, endY)));

                    if (gCost < neighbor.gCost) {
                        neighbor.gCost = gCost;
                        neighbor.fCost = gCost + neighbor.hCost;
                        neighbor.parent = current;
                        allNodes.put(key, neighbor);
                        openSet.add(neighbor);
                    }
                }
            }
        }

        return new ArrayList<>(); // no path
    }

    private boolean isInBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    private double heuristic(int x1, int y1, int x2, int y2) {
        return Math.hypot(x1 - x2, y1 - y2);
    }

    private List<Point> reconstructPath(Node end) {
        LinkedList<Point> path = new LinkedList<>();
        Node current = end;
        while (current != null) {
            path.addFirst(new Point(current.x, current.y));
            current = current.parent;
        }
        return path;
    }

    private static class Node {
        int x, y;
        Node parent;
        double gCost;
        double hCost;
        double fCost;

        Node(int x, int y, Node parent, double gCost, double hCost) {
            this.x = x;
            this.y = y;
            this.parent = parent;
            this.gCost = gCost;
            this.hCost = hCost;
            this.fCost = gCost + hCost;
        }

        String key() {
            return x + "," + y;
        }
    }
}
