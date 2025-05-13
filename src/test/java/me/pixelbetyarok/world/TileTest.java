package me.pixelbetyarok.world;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TileTest {

    @Test
    void testConstructorAndGetters() {
        Tile tile = new Tile(1, 2, 10.5, Terrain.PLAIN, Nature.GRASS);
        assertEquals(1, tile.getPosX());
        assertEquals(2, tile.getPosY());
        assertEquals(10.5, tile.getHeight());
        assertEquals(Terrain.PLAIN, tile.getTerrain());
        assertEquals(Nature.GRASS, tile.getNature());
        assertEquals(100, tile.getResource(), "Default resource for GRASS");
        assertEquals(1.0, tile.getMovementSpeed(), "Movement speed for PLAIN");
        assertEquals(1, tile.getViewRange(), "View range for PLAIN");
        assertNotNull(tile.getEntities());
        assertTrue(tile.getEntities().isEmpty());
        assertNotNull(tile.getView());
    }

    @Test
    void testResetResource() {
        Tile tile = new Tile(0, 0, 0, Terrain.HILL, Nature.TREE);
        assertEquals(1000, tile.getResource(), "Initial resource for TREE");
        tile.setNature(Nature.BUSH);
        tile.resetResource();
        assertEquals(500, tile.getResource(), "Resource after changing to BUSH and resetting");
        tile.setNature(Nature.EMPTY);
        tile.resetResource();
        assertEquals(0, tile.getResource(), "Resource for EMPTY");
    }

    @Test
    void testDrainResource() {
        Tile tile = new Tile(0, 0, 0, Terrain.MOUNTAIN, Nature.GRASS);
        assertEquals(100, tile.getResource());
        tile.drainResource(30);
        assertEquals(70, tile.getResource(), "Resource after draining 30");
        tile.drainResource(80); // Drain more than available
        assertEquals(0, tile.getResource(), "Resource after draining more than available");
        assertEquals(Nature.EMPTY, tile.getNature(), "Nature should change to EMPTY when resource is depleted");
    }

    @Test
    void testSetMovementSpeed() {
        Tile plainTile = new Tile(0, 0, 0, Terrain.PLAIN, Nature.GRASS);
        assertEquals(1.0, plainTile.getMovementSpeed(), "Movement speed for PLAIN, GRASS");

        Tile hillTile = new Tile(0, 0, 0, Terrain.HILL, Nature.BUSH);
        assertEquals(0.75, hillTile.getMovementSpeed(), "Movement speed for HILL, BUSH");

        Tile mountainTile = new Tile(0, 0, 0, Terrain.MOUNTAIN, Nature.TREE);
        assertEquals(0.25, mountainTile.getMovementSpeed(), "Movement speed for MOUNTAIN, TREE");

        Tile waterTile = new Tile(0, 0, 0, Terrain.PLAIN, Nature.WATER);
        assertEquals(0.125, waterTile.getMovementSpeed(), "Movement speed for WATER");
        
        // Test that nature takes precedence for water
        Tile waterOnHill = new Tile(0,0,0, Terrain.HILL, Nature.WATER);
        assertEquals(0.125, waterOnHill.getMovementSpeed(), "Movement speed for WATER on HILL");
    }

    @Test
    void testViewRange() {
        Tile plainTile = new Tile(0, 0, 0, Terrain.PLAIN, Nature.GRASS);
        assertEquals(1, plainTile.getViewRange(), "View range for PLAIN");

        Tile hillTile = new Tile(0, 0, 0, Terrain.HILL, Nature.BUSH);
        assertEquals(2, hillTile.getViewRange(), "View range for HILL");

        Tile mountainTile = new Tile(0, 0, 0, Terrain.MOUNTAIN, Nature.TREE);
        assertEquals(3, mountainTile.getViewRange(), "View range for MOUNTAIN");
    }
    
    // updateView is harder to test directly without UI, but we can check side effects like movement speed
    @Test
    void testUpdateViewSideEffects() {
        Tile tile = new Tile(0, 0, 0, Terrain.PLAIN, Nature.GRASS);
        assertEquals(1.0, tile.getMovementSpeed());
        tile.setNature(Nature.WATER); // This alone doesn't update movement speed
        assertNotEquals(0.125, tile.getMovementSpeed()); 
        tile.updateView(""); // updateView should call setMovementSpeed
        assertEquals(0.125, tile.getMovementSpeed(), "Movement speed should update after updateView for WATER");
    }

}
