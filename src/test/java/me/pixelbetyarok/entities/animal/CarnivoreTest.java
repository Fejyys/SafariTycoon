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

import javafx.scene.image.Image;
import javafx.scene.layout.Pane; // Required for view mocking

import java.util.ArrayList; // Ensure ArrayList is imported

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class CarnivoreTest {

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
    private Group mockGroup; // Mock the Group directly for Carnivore tests
    @Mock
    private Herbivore mockHerbivore; // Mock Herbivore for handleOpposing tests

    private MockedStatic<Engine> engineStaticMock;

    // Concrete implementation for testing abstract Carnivore class
    static class TestCarnivore extends Carnivore {
        public TestCarnivore(Point position) {
            super(position);
            // Mock the view to avoid JavaFX initialization issues
            view = Mockito.mock(Pane.class);
            // Set the mocked group instance
            this.group = Mockito.mock(Group.class);
        }

        // Override abstract methods from Animal that Carnivore doesn't implement
        @Override
        protected int getMaxAge() {
            return 100; // Example value
        }

        @Override
        protected Image getImage() {
            return null; // Not needed for these tests
        }

        @Override
        protected int getSellPrice() {
            return 50; // Example value
        }

        @Override
        public void createView() {
            if (view == null) {
                view = Mockito.mock(Pane.class);
            }
        }

        @Override
        protected int getSize() {
            return 20; // Example value
        }

        // Helper to directly set hunger for testing
        public void setTestHunger(double hunger) {
            this.hunger = hunger;
        }

        // Helper to access the group for verification
        public Group getTestGroup() {
            return this.group;
        }
    }

    private TestCarnivore carnivore;

    @BeforeEach
    void setUp() {
        engineStaticMock = Mockito.mockStatic(Engine.class);
        engineStaticMock.when(Engine::getInstance).thenReturn(mockEngine);

        when(mockEngine.getGameSpeed()).thenReturn(mockGameSpeed);
        when(mockEngine.getDifficulty()).thenReturn(mockDifficulty);
        when(mockEngine.getMap()).thenReturn(mockMap);

        when(mockGameSpeed.getModifier()).thenReturn(1.0);
        when(mockDifficulty.getModifier()).thenReturn(1);
        when(mockMap.getTile(any(Point.class))).thenReturn(mockTile);
        when(mockTile.getNature()).thenReturn(Nature.GRASS);

        // Prepare a non-empty 2D list for the map grid
        ArrayList<Tile> tileRow = new ArrayList<>();
        tileRow.add(mockTile); // Use the existing mockTile
        ArrayList<ArrayList<Tile>> mapGrid = new ArrayList<>();
        mapGrid.add(tileRow);

        // Mock the getTiles() method of the Map to return the prepared grid
        // Assuming the method on Map class is getTiles(). This is a common convention.
        // If this assumption is incorrect, tests might fail with an unstubbed method error for mockMap.
        when(mockMap.getTiles()).thenReturn(mapGrid);

        carnivore = new TestCarnivore(mockPosition);
        // Ensure the group used by carnivore is the one we can verify
        // The TestCarnivore constructor already assigns a mock group.
        // We can re-assign if needed, but it's better to use the one from constructor.
        // carnivore.setGroup(mockGroup); // This would override the one set in
        // TestCarnivore constructor
        // For clarity, let's get the group from the TestCarnivore instance to ensure
        // we're using the correct mock
        mockGroup = carnivore.getTestGroup();
    }

    @AfterEach
    void tearDown() {
        engineStaticMock.close();
    }

    @Test
    void testCarnivoreInitialization() {
        assertNotNull(carnivore);
        assertEquals(Decision.HUNT, carnivore.getFoodDecision());
    }

    @Test
    void testGetFoodDecision() {
        assertEquals(Decision.HUNT, carnivore.getFoodDecision());
    }

    @Test
    void testHandleOpposing_HerbivoreAndHungry_DesignatesHuntTarget() {
        carnivore.setTestHunger(200); // hunger < 300
        when(mockHerbivore.distanceTo(carnivore)).thenReturn(10.0); // distance >= 6

        carnivore.handleOpposing(mockHerbivore);

        verify(mockGroup).designateHuntTarget(mockHerbivore);
        verify(mockGroup, never()).caught(mockHerbivore);
    }

    @Test
    void testHandleOpposing_HerbivoreHungryAndClose_DesignatesAndCatches() {
        carnivore.setTestHunger(200); // hunger < 300
        when(mockHerbivore.distanceTo(carnivore)).thenReturn(5.0); // distance < 6

        carnivore.handleOpposing(mockHerbivore);

        verify(mockGroup).designateHuntTarget(mockHerbivore);
        verify(mockGroup).caught(mockHerbivore);
    }

    @Test
    void testHandleOpposing_HerbivoreNotHungry_DoesNothing() {
        carnivore.setTestHunger(350); // hunger >= 300

        carnivore.handleOpposing(mockHerbivore);

        verify(mockGroup, never()).designateHuntTarget(any(Herbivore.class));
        verify(mockGroup, never()).caught(any(EntityLogic.class));
    }

    @Test
    void testHandleOpposing_NotHerbivore_DoesNothing() {
        EntityLogic otherEntity = Mockito.mock(EntityLogic.class); // Could be another Carnivore or different entity
        carnivore.setTestHunger(200); // hunger < 300

        carnivore.handleOpposing(otherEntity);

        verify(mockGroup, never()).designateHuntTarget(any(Herbivore.class));
        verify(mockGroup, never()).caught(any(EntityLogic.class));
    }

    // Test for fromString - current implementation returns null
    @Test
    void testFromString_ReturnsNull() {
        assertNull(Carnivore.fromString("AnyString"));
    }
}
