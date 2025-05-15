package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.core.GameSpeed;
import me.pixelbetyarok.core.Difficulty;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.ui.CursorOption;
import me.pixelbetyarok.world.Map;
import me.pixelbetyarok.world.Point;
import me.pixelbetyarok.world.Tile;
// import me.pixelbetyarok.world.Terrain; // Removed unused import
import me.pixelbetyarok.world.Nature;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.core.Money;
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
import javafx.scene.layout.Pane;
import me.pixelbetyarok.entities.EntityLogic; // Added import

import java.util.ArrayList; // Added import
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class AnimalTest {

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
    private GameMenuController mockGameMenuController;
    @Mock
    private Money mockMoney;
    @Mock
    private Pane mockPane;

    private MockedStatic<Engine> engineStaticMock;
    private MockedStatic<GameMenuController> gameMenuControllerStaticMock;

    // Concrete implementation for testing abstract Animal class
    static class TestAnimal extends Animal {
        public TestAnimal(Point position) {
            super(position);
            // Mock the view to avoid JavaFX initialization issues
            view = Mockito.mock(Pane.class);
        }

        // New constructor for creating an animal without a parent, for group testing
        public TestAnimal(Point position, boolean createIndependentGroup) {
            super(position);
            if (createIndependentGroup) {
                this.group = new Group(this); // Ensure it has its own group
            }
            view = Mockito.mock(Pane.class);
        }

        public TestAnimal(Point position, Animal parent) {
            super(position, parent);
            view = Mockito.mock(Pane.class);
        }

        @Override
        public Decision getFoodDecision() {
            return Decision.HUNT; // Or any other appropriate decision
        }

        @Override
        protected int getMaxAge() {
            return 10; // Example max age
        }

        @Override
        protected void handleOpposing(EntityLogic entity) {
            // No-op for this test class
        }

        @Override
        protected Image getImage() {
            return null; // Not needed for these tests
        }

        @Override
        protected int getSellPrice() {
            return 10; // Example sell price
        }

        @Override
        public void createView() {
            // Override to prevent JavaFX calls if not testing UI interactions directly
            // If view interactions are tested, ensure JavaFX is initialized or mock Pane
            if (view == null) {
                view = Mockito.mock(Pane.class);
            }
        }

        @Override
        protected int getSize() { // Added missing method
            return 10; // Example size
        }
    }

    private TestAnimal animal;

    @BeforeEach
    void setUp() {
        engineStaticMock = Mockito.mockStatic(Engine.class);
        gameMenuControllerStaticMock = Mockito.mockStatic(GameMenuController.class);

        engineStaticMock.when(Engine::getInstance).thenReturn(mockEngine);
        gameMenuControllerStaticMock.when(GameMenuController::getInstance).thenReturn(mockGameMenuController);

        when(mockEngine.getGameSpeed()).thenReturn(mockGameSpeed);
        when(mockEngine.getDifficulty()).thenReturn(mockDifficulty);
        when(mockEngine.getMap()).thenReturn(mockMap);
        when(mockEngine.getMoney()).thenReturn(mockMoney);

        when(mockGameSpeed.getModifier()).thenReturn(1.0);
        when(mockDifficulty.getModifier()).thenReturn(1);
        when(mockMap.getTile(any(Point.class))).thenReturn(mockTile);
        when(mockTile.getNature()).thenReturn(Nature.GRASS); // Default tile nature

        // Create a mock map for the pathfinder
        ArrayList<ArrayList<Tile>> mockLevelTiles = new ArrayList<>();
        ArrayList<Tile> tileRow = new ArrayList<>();
        tileRow.add(mockTile); // Add at least one tile to the row
        mockLevelTiles.add(tileRow); // Add the row to the level tiles
        when(mockMap.getTiles()).thenReturn(mockLevelTiles);

        animal = new TestAnimal(mockPosition);
        // Ensure view is created and mocked if not done in constructor
        animal.createView();
    }

    @AfterEach
    void tearDown() {
        engineStaticMock.close();
        gameMenuControllerStaticMock.close();
    }

    @Test
    void testAnimalInitialization() {
        assertEquals(0, animal.getAge());
        assertEquals(400, animal.getHunger());
        assertEquals(400, animal.getThirst());
        assertNotNull(animal.getGroup());
        // assertEquals(Decision.WANDER, animal.getGroup().getCurrentDecision()); //
        // Verify initial decision - Method not available in Group
    }

    @Test
    void testAnimalInitializationWithParent() {
        TestAnimal parentAnimal = new TestAnimal(new Point(0, 0));
        TestAnimal childAnimal = new TestAnimal(mockPosition, parentAnimal);
        assertEquals(0, childAnimal.getAge());
        assertEquals(400, childAnimal.getHunger());
        assertEquals(400, childAnimal.getThirst());
        assertNotNull(childAnimal.getGroup());
        assertSame(parentAnimal.getGroup(), childAnimal.getGroup(), "Child animal should share the parent's group.");
        assertTrue(parentAnimal.getGroup().getAnimals().contains(childAnimal),
                "Child animal should be in the parent's group list.");
    }

    @Test
    void testAnimalInitializationWithNullParent() {
        TestAnimal childAnimal = new TestAnimal(mockPosition, null);
        assertEquals(0, childAnimal.getAge());
        assertEquals(400, childAnimal.getHunger());
        assertEquals(400, childAnimal.getThirst());
        assertNotNull(childAnimal.getGroup());
        assertTrue(childAnimal.getGroup().getAnimals().contains(childAnimal), "Animal should be in its own group.");
        assertEquals(1, childAnimal.getGroup().getAnimals().size(), "Animal's group should only contain itself.");
        // assertEquals(Decision.WANDER, childAnimal.getGroup().getCurrentDecision());
        // // Method not available in Group
    }

    @Test
    void testIncreaseAge() {
        animal.increaseAge();
        assertEquals(1, animal.getAge());
    }

    @Test
    void testDeathByOldAge() {
        for (int i = 0; i < 10; i++) { // Reach max age
            animal.increaseAge();
        }
        // Needs more than maxAge to have a chance to die by old age.
        // The exact logic involves randomness, so we test if it *can* die.
        boolean died = false;
        for (int i = 0; i < 50 && !died; i++) { // Try a few times past max age
            if (animal.increaseAge()) { // if true, it means it died
                died = true;
            }
        }
        assertTrue(died, "Animal should have a chance to die after exceeding max age significantly.");
    }

    @Test
    void testHandleNeeds_HungerAndThirstDecrease() {
        animal.increaseAge(); // Increase age so hunger/thirst can decrease
        double initialHunger = animal.getHunger();
        double initialThirst = animal.getThirst();
        animal.handleNeeds();
        assertTrue(animal.getHunger() < initialHunger, "Hunger should decrease");
        assertTrue(animal.getThirst() < initialThirst, "Thirst should decrease");
    }

    @Test
    void testHandleNeeds_TriggersFoodDecision() {
        // Force hunger to a low value
        animal.hunger = 200; // Below threshold of 300
        animal.handleNeeds();
        // Verify that the group's addDecision was called with HUNT (or the relevant
        // food decision)
        // This requires spying or verifying interaction with the Group object,
        // which might need the Group class to be mockable or have its methods
        // verifiable.
        // For simplicity, we'll assume the logic inside addDecision works if called.
        // A more thorough test would involve a spy on the animal's group.
        Group spyGroup = Mockito.spy(animal.getGroup());
        animal.setGroup(spyGroup);
        animal.handleNeeds();
        verify(spyGroup, atLeastOnce()).addDecision(Decision.HUNT);
    }

    @Test
    void testHandleNeeds_TriggersThirstDecision() {
        animal.thirst = 200; // Below threshold of 250
        Group spyGroup = Mockito.spy(animal.getGroup());
        animal.setGroup(spyGroup);
        animal.handleNeeds();
        verify(spyGroup, atLeastOnce()).addDecision(Decision.THIRST);
    }

    @Test
    void testHandleNeeds_DeathByStarvation() {
        animal.hunger = 0;
        assertFalse(animal.handleNeeds());
    }

    @Test
    void testHandleNeeds_DeathByThirst() {
        animal.thirst = 0;
        assertFalse(animal.handleNeeds());
    }

    @Test
    void testHandleTile_WaterTile() {
        when(mockTile.getNature()).thenReturn(Nature.WATER);
        Point waterLocation = new Point(1, 1);
        when(mockTile.getPosX()).thenReturn(1);
        when(mockTile.getPosY()).thenReturn(1);

        Group spyGroup = Mockito.spy(animal.getGroup());
        animal.setGroup(spyGroup);

        animal.handleTile(mockTile);

        verify(spyGroup).rememberWater(waterLocation);
    }

    @Test
    void testDrink_Success() {
        animal.thirst = 100;
        animal.setTarget(mockPosition); // Assume target is a water source tile // Changed to setter
        when(mockMap.getTile(mockPosition)).thenReturn(mockTile);
        when(mockTile.getNature()).thenReturn(Nature.WATER);

        boolean finishedDrinking = false;
        for (int i = 0; i < 5 && !finishedDrinking; i++) { // Drink for a few ticks
            finishedDrinking = animal.drink(1.0); // tpf = 1.0
        }
        assertTrue(animal.getThirst() > 100);
        if (finishedDrinking) {
            assertEquals(Animal.maxNeeds, animal.getThirst());
        }
    }

    @Test
    void testDrink_TargetNotWater() {
        animal.thirst = 100;
        animal.setTarget(mockPosition); // Changed to setter
        when(mockMap.getTile(mockPosition)).thenReturn(mockTile);
        when(mockTile.getNature()).thenReturn(Nature.GRASS); // Not water

        Group spyGroup = Mockito.spy(animal.getGroup());
        animal.setGroup(spyGroup);

        boolean finishedDrinking = animal.drink(1.0);

        assertFalse(finishedDrinking);
        assertEquals(100, animal.getThirst()); // Thirst should not change
        verify(spyGroup).act(Decision.THIRST); // Should look for water again
    }

    @Test
    void testDie() {
        // Point currentTilePosition = new Point(5,5); // Removed unused variable
        // animal.position = currentTilePosition; // Set a specific position for the
        // animal
        // Instead of directly setting position, we can re-initialize the animal at the
        // desired position
        // or mock the getPosition() method if that's more appropriate for the test's
        // intent.
        // For now, let's assume the animal's initial position is sufficient or can be
        // set via constructor/setter if available.
        // If direct position manipulation is crucial, EntityLogic might need a
        // setPosition method or make 'position' protected.
        // For this fix, I'll assume the existing mockPosition or a new TestAnimal
        // instance is used.
        // If the test specifically needs to change position *after* initial setup, that
        // needs a different approach.

        // Re-creating animal at a specific tile for this test or ensuring mockPosition
        // aligns.
        // Let's use the mockPosition and ensure the map mock handles it.
        when(mockMap.getTile(mockPosition)).thenReturn(mockTile); // Ensure this is set for the animal's current
                                                                  // position

        animal.die();

        verify(mockEngine).addToRemovedAnimals(animal);
        verify(mockEngine).despawn(animal);
        // verify(mockMap.getTile(currentTilePosition)).removeEntity(animal); // Check
        // with the specific tile
        verify(mockMap.getTile(mockPosition)).removeEntity(animal); // Verify with animal's actual position
        assertFalse(animal.isAlive());
    }

    @Test
    void testHandleSeenEntities_SubsumeGroup() {
        // Create otherAnimal with an independent group
        TestAnimal otherAnimal = new TestAnimal(new Point(1, 2), true);
        Group initialGroupAnimal = animal.getGroup();
        Group initialGroupOther = otherAnimal.getGroup();

        assertNotNull(initialGroupAnimal, "Animal's group should not be null");
        assertNotNull(initialGroupOther, "Other animal's group should not be null");
        assertNotSame(initialGroupAnimal, initialGroupOther, "Groups should initially be different instances.");
        assertTrue(initialGroupOther.getAnimals().contains(otherAnimal), "Other animal should be in its own group.");
        assertFalse(initialGroupAnimal.getAnimals().contains(otherAnimal),
                "Other animal should not initially be in animal's group.");

        HashSet<EntityLogic> seenEntities = new HashSet<>();
        seenEntities.add(otherAnimal);

        animal.handleSeenEntities(seenEntities);

        assertSame(animal.getGroup(), otherAnimal.getGroup());
        assertTrue(animal.getGroup().getAnimals().contains(otherAnimal));
    }

    @Test
    void testRemoveGroup() {
        Group originalGroup = animal.getGroup();
        TestAnimal member = new TestAnimal(new Point(1, 1));
        originalGroup.addAnimal(member);
        assertSame(originalGroup, member.getGroup());

        animal.removeGroup();
        Group newGroup = animal.getGroup();

        assertNotSame(originalGroup, newGroup);
        assertTrue(newGroup.getAnimals().contains(animal));
        assertEquals(1, newGroup.getAnimals().size());
        // The other member should ideally also get a new group or be handled,
        // but current Animal#removeGroup only resets the calling animal's group.
        // This test verifies the behavior of removeGroup as is.
        // If `member` was part of `originalGroup` and `animal` was the leader,
        // `member` might still refer to `originalGroup` or be orphaned.
        // The test for Group.removeAnimal would cover that aspect.
        // For now, we just check animal's new group.
    }

    @Test
    void testFillHunger() {
        animal.hunger = 50;
        animal.fillHunger();
        assertEquals(Animal.maxNeeds, animal.getHunger());
    }

    @Test
    void testEat_ReturnsFalse() {
        // The base Animal.eat() method always returns false.
        // Specific animal types (Herbivore/Carnivore) will override this.
        assertFalse(animal.eat(1.0), "Base Animal.eat() should return false.");
    }
}
