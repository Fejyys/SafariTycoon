package me.pixelbetyarok.core.minimap;

import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Terrain;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;

public class MinimapSampler {

    // Corrected method to get terrain data
    public static ArrayList<ArrayList<Terrain>> terrains(Map map, int width, int height) {
        ArrayList<ArrayList<Terrain>> terrains = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            ArrayList<Tile> tileRow = map.getTiles().get(y);  // Directly access the row by y
            ArrayList<Terrain> row = new ArrayList<>();
            for (int x = 0; x < width; x++) {
                row.add(tileRow.get(x).getTerrain());  // Directly access the tile by x
                System.out.print(tileRow.get(x).getTerrain() + " ");
            }
            terrains.add(row);
        }
        System.out.println();  // Newline after printing one row of tiles
        return terrains;
    }

    // Corrected method to get nature data
    public static ArrayList<ArrayList<Nature>> natures(Map map, int width, int height) {
        ArrayList<ArrayList<Nature>> natures = new ArrayList<>();
        for (int y = 0; y < height; y++) {
            ArrayList<Tile> tileRow = map.getTiles().get(y);  // Directly access the row by y
            ArrayList<Nature> row = new ArrayList<>();
            for (int x = 0; x < width; x++) {
                row.add(tileRow.get(x).getNature());  // Directly access the tile by x
                System.out.print(tileRow.get(x).getNature() + " ");
            }
            natures.add(row);
        }
        System.out.println();  // Newline after printing one row of tiles
        return natures;
    }
}
