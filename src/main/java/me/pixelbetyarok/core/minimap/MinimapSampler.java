package me.pixelbetyarok.core.minimap;

import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Terrain;
import me.pixelbetyarok.world.Tile;

import java.util.ArrayList;

public class MinimapSampler {

    public static ArrayList<ArrayList<Terrain>> sample(Map map, int width, int height) {
        ArrayList<ArrayList<Terrain>> samples = new ArrayList<>();
        for(int y = 0; y < height; y++) {
            ArrayList<Tile> tileRow = map.getTiles().get(map.getTiles().size() * (y / height));
            ArrayList<Terrain> row = new ArrayList<>();
            for(int x = 0; x < width; x++) {
                row.add(tileRow.get(tileRow.size() * (x / width)).getTerrain());
            }
            samples.add(row);
        }
        return samples;
    }

}
