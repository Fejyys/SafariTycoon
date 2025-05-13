package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.core.GameSpeed;
import me.pixelbetyarok.core.Difficulty;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.entities.EntityLogic;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import javafx.scene.image.Image; // Required for TestHerbivore
import javafx.scene.layout.Pane; // Required for view mocking

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class HerbivoreTest {

    @Mock
    private Point mockPosition;
    @Mock
    private Engine mockEngine;
    @Mock
    private GameSpeed mockGameSpeed;
    @Mock
    private Difficulty mockDifficulty;
    @Mock
    private Map mockMap;
    @Mock
    private Tile mockTile;
    @Mock
    private Group mockGroup;
    @Mock
    private Carnivore mockCarnivore; // For testing handleOpposing

    private MockedStatic<Engine> engineStaticMock;

    // Concrete implementation for testing abstract Herbivore class
    static class TestHerbivore extends Herbivore {
        public TestHerbivore(Point position) {
            super(position);
        }

        // Minimal implementation for abstract methods from Animal
        @Override
        public Decision getFoodDecision() {
            return super.getFoodDecision(); // Or Decision.HUNGER directly
        }

        @Override
        protected int getMaxAge() {
            return 100; // Arbitrary value for testing
        }

        @Override
        protected void handleOpposing(EntityLogic entity) {
            super.handleOpposing(entity);
        }

        @Override
        protected Image getImage() {
            return null; // Not relevant for these tests
        }

        @Override
        protected int getSellPrice() {
            return 0; // Not relevant for these tests
        }

        @Override
        public void createView() {
            // Mock or minimal implementation if needed by superclass logic
            this.view = mock(Pane.class);
        }

        @Override
        protected int getSize() {
            return 1; // Arbitrary value
        }
    }

    private TestHerbivore herbivore;

    @BeforeEach
    void setUp() {
        engineStaticMock = Mockito.mockStatic(Engine.class);
        engineStaticMock.when(Engine::getInstance).thenReturn(mockEngine);

        when(mockEngine.getGameSpeed()).thenReturn(mockGameSpeed);
        when(mockEngine.getDifficulty()).thenReturn(mockDifficulty);
        when(mockEngine.getMap()).thenReturn(mockMap);

        when(mockGameSpeed.getModifier()).thenReturn(1.0);
        when(mockMap.getTile(any(Point.class))).thenReturn(mockTile);
        when(mockMap.getTile(mockPosition)).thenReturn(mockTile); // Ensure the animal's current tile is mocked

        // Add this line to mock getTiles()
        ArrayList<ArrayList<Tile>> mockTiles = new ArrayList<>();
        ArrayList<Tile> row = new ArrayList<>();
        row.add(mockTile); // Add at least one tile to the row
        mockTiles.add(row); // Add the row to the map
        when(mockMap.getTiles()).thenReturn(mockTiles);

        herbivore = new TestHerbivore(mockPosition);
        herbivore.setGroup(mockGroup); // Set the mocked group
        herbivore.createView(); // Ensure view is created
    }

    @AfterEach
    void tearDown() {
        engineStaticMock.close();
    }

    @Test
    void testHerbivoreInitialization() {
        assertNotNull(herbivore);
        assertEquals(mockPosition, herbivore.getPosition());
    }

    @Test
    void testOnUpdate_CallsSuper() {
        // This test is a bit conceptual as super.onUpdate does a lot.
        // We're mostly ensuring it doesn't crash and that basic needs might be handled.
        // Spying on the animal to verify super.onUpdate was called if it wasn't final.
        // For now, just call it and check for no exceptions.
        assertDoesNotThrow(() -> herbivore.onUpdate(0.1));
    }

    @Test
    void testHandleTile_FoodSource_RemembersFood() {
        when(mockTile.getNature()).thenReturn(Nature.GRASS);
        when(mockTile.getPosX()).thenReturn(1); // Example coordinates
        when(mockTile.getPosY()).thenReturn(2);
        Point foodLocation = new Point(1, 2);

        herbivore.handleTile(mockTile);

        verify(mockGroup).rememberFood(foodLocation);
    }

    @Test
    void testHandleTile_NonFoodSource_DoesNotRememberFood() {
        when(mockTile.getNature()).thenReturn(Nature.WATER); // Non-food source
        herbivore.handleTile(mockTile);
        verify(mockGroup, never()).rememberFood(any(Point.class));
    }

    @Test
    void testHandleOpposing_Carnivore_AddsFleeDecision() {
        herbivore.handleOpposing(mockCarnivore);
        verify(mockGroup).addDecision(Decision.FLEE);
    }

    @Test
    void testHandleOpposing_NonCarnivore_DoesNothing() {
        EntityLogic nonCarnivoreEntity = mock(EntityLogic.class); // A generic entity
        herbivore.handleOpposing(nonCarnivoreEntity);
        verify(mockGroup, never()).addDecision(Decision.FLEE);
    }

    @Test
    void testEat_Success_HungerIncreases_ResourceDrains() {
        herbivore.hunger = 100; // Not full
        herbivore.setTarget(mockPosition); // Target is the current tile for simplicity
        when(mockTile.getNature()).thenReturn(Nature.GRASS); // Food source
        when(mockGameSpeed.getModifier()).thenReturn(1.0);

        boolean result = herbivore.eat(0.1); // tpf value

        assertTrue(herbivore.getHunger() > 100, "Hunger should increase after eating.");
        verify(mockTile).drainResource(anyDouble());
        assertFalse(result, "Eat should return false if not fully satiated yet.");
    }
    
    @Test
    void testEat_FullySatiated_ReturnsTrue() {
        herbivore.hunger = Animal.maxNeeds; // Fully satiated
        herbivore.setTarget(mockPosition);
        when(mockTile.getNature()).thenReturn(Nature.GRASS);

        boolean result = herbivore.eat(0.1);

        assertTrue(result, "Eat should return true when hunger is at max.");
        assertEquals(Animal.maxNeeds, herbivore.getHunger());
        verify(mockTile, never()).drainResource(anyDouble());
    }

    @Test
    void testEat_TargetNotFood_GroupActsHunger() {
        herbivore.hunger = 100;
        herbivore.setTarget(mockPosition);
        when(mockTile.getNature()).thenReturn(Nature.WATER); // Not a food source

        boolean result = herbivore.eat(0.1);

        assertFalse(result);
        assertEquals(100, herbivore.getHunger()); // Hunger should not change
        verify(mockGroup).act(Decision.HUNGER);
        verify(mockTile, never()).drainResource(anyDouble());
    }
    
    @Test
    void testEat_HungerMaxedOut_ReturnsTrueAndSetsToMax() {
        herbivore.hunger = Animal.maxNeeds + 50; // Over max needs
        herbivore.setTarget(mockPosition);
        when(mockTile.getNature()).thenReturn(Nature.GRASS);

        boolean result = herbivore.eat(0.1);

        assertTrue(result, "Eat should return true when hunger is already at or above max.");
        assertEquals(Animal.maxNeeds, herbivore.getHunger(), "Hunger should be capped at maxNeeds.");
        verify(mockTile, never()).drainResource(anyDouble()); // Should not consume if already full
    }


    @Test
    void testGetFoodDecision() {
        assertEquals(Decision.HUNGER, herbivore.getFoodDecision());
    }
}
