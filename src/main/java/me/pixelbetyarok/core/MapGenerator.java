package me.pixelbetyarok.core;

import com.almasb.fxgl.core.math.FXGLMath;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Terrain;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;
import java.util.Random;

public class MapGenerator {

    private MapGenerator() {}

    private static Terrain getTileTerrain(double sample) {
        if (sample > 0.7) return Terrain.MOUNTAIN;
        if (sample > 0.3) return Terrain.HILL;
        return Terrain.PLAIN;
    }

    private static Nature getTileNature(double sample) {
        if (sample > 0.9) return Nature.WATER;
        if (sample > 0.8) return Nature.TREE;
        if (sample > 0.7) return Nature.BUSH;
        if (sample > 0.5) return Nature.GRASS;
        return Nature.EMPTY;
    }

    public static ArrayList<ArrayList<Tile>> generateMap(long seed, int width, int height) {
        Random random = FXGLMath.getRandom(seed);
        int terrainOffsetX = random.nextInt();
        int terrainOffsetY = random.nextInt();
        int natureOffsetX = random.nextInt();
        int natureOffsetY = random.nextInt();
        ArrayList<ArrayList<Tile>> map = new ArrayList<>();
        ArrayList<Point> sources = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            ArrayList<Tile> row = new ArrayList<>();
            for (int x = 0; x < width; x++) {
                double terrainSample = FXGLMath.noise2D(x + terrainOffsetX, y + terrainOffsetY);
                double natureSample = FXGLMath.noise2D(x + natureOffsetX, y + natureOffsetY);
                if(0.91 < natureSample && natureSample < 0.92) {
                    sources.add(new Point(x, y));
                }
                Terrain terrain = getTileTerrain(terrainSample);
                Nature nature = getTileNature(natureSample);
                double tileHeight = terrainSample * 150;
                Tile tile = new Tile(x, y, tileHeight, terrain, nature);
                row.add(tile);
            }
            map.add(row);
        }
        simulateRivers(map, sources);
        return map;
    }

    private static void simulateRivers(ArrayList<ArrayList<Tile>> map, ArrayList<Point> sources) {
        // TODO: implement river simulation
    }

}
