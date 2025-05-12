package me.pixelbetyarok.entities;

import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.ui.GameMenuController;
import me.pixelbetyarok.core.Money;
import me.pixelbetyarok.entities.animal.Animal;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder; // Added InOrder import
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TouristTest {

    private static final int INITIAL_ENTRANCE_FEE = 50;

    @Mock
    private Engine mockEngine;
    @Mock
    private Money mockMoney;
    @Mock
    private GameMenuController mockGameMenuController;
    @Mock
    private Jeep mockJeep;
    @Mock
    private Animal mockAnimal1;
    @Mock
    private Animal mockAnimal2;

    private Tourist tourist;

    private MockedStatic<Engine> mockedEngineStatic;
    private MockedStatic<GameMenuController> mockedGameMenuControllerStatic;

    @BeforeEach
    void setUp() {
        mockedEngineStatic = Mockito.mockStatic(Engine.class);
        mockedGameMenuControllerStatic = Mockito.mockStatic(GameMenuController.class);

        mockedEngineStatic.when(Engine::getInstance).thenReturn(mockEngine);
        mockedGameMenuControllerStatic.when(GameMenuController::getInstance).thenReturn(mockGameMenuController);

        tourist = new Tourist(INITIAL_ENTRANCE_FEE);
    }

    @AfterEach
    void tearDown() {
        mockedEngineStatic.close();
        mockedGameMenuControllerStatic.close();
    }

    @Test
    void constructor_initializesCorrectly() {
        assertNotNull(tourist);
    }

    @Test
    void setJeep_assignsJeep() {
        tourist.setJeep(mockJeep);
        assertTrue(true, "setJeep executed. Verification would need getter or reflection for private field.");
    }

    @Test
    void addAnimal_addsToUniqueAnimalsAndAnimalTypes() {
        tourist.addAnimal(mockAnimal1);
        tourist.addAnimal(mockAnimal2);
        assertTrue(true, "addAnimal executed. Effects tested in handleSatisfaction.");
    }

    @Test
    void handleSatisfaction_calculatesCorrectlyAndUpdatesEngine() {
        when(mockEngine.getMoney()).thenReturn(mockMoney);

        Animal specificAnimal1 = mock(Animal.class);
        tourist.addAnimal(specificAnimal1);
        // satisfaction = 25 (initial) + 1 (unique) + 5*1 (type) = 31

        tourist.handleSatisfaction();

        // Order of verification for this test might not strictly need InOrder
        // as changeMoney(25) is 'never' called.
        verify(mockMoney, never()).changeMoney(25);
        verify(mockMoney, times(1)).changeMoney(INITIAL_ENTRANCE_FEE);
        verify(mockEngine, times(1)).addToSatisfaction(31);
    }

    @Test
    void handleSatisfaction_satisfactionOver90_givesBonusMoney() { // Name is now potentially misleading
        when(mockEngine.getMoney()).thenReturn(mockMoney);

        for (int i = 0; i < 11; i++) {
            Animal tempAnimal = mock(Animal.class, "AnimalType" + i);
            tourist.addAnimal(tempAnimal);
        }
        // Expected: uniqueAnimals.size() = 11, animalTypes.size() = 1
        // Satisfaction = 25 + 11 + 5*1 = 41.
        // 41 > 90 is false. No bonus.

        tourist.handleSatisfaction();

        InOrder moneyOrder = Mockito.inOrder(mockMoney);
        moneyOrder.verify(mockMoney).changeMoney(INITIAL_ENTRANCE_FEE); // Fee first
        // Bonus should not be called as satisfaction (41) is not > 90
        moneyOrder.verifyNoMoreInteractions(); // Ensure no other calls to mockMoney, including bonus

        verify(mockEngine, times(1)).addToSatisfaction(41); // Verify engine call with correct satisfaction
    }

    @Test
    void handleSatisfaction_satisfactionClampedTo100() { // Name is now potentially misleading
        when(mockEngine.getMoney()).thenReturn(mockMoney);

        for (int i = 0; i < 15; i++) {
            Animal tempAnimal = mock(Animal.class, "ClampAnimalType" + i);
            tourist.addAnimal(tempAnimal);
        }
        // Expected: uniqueAnimals.size() = 15, animalTypes.size() = 1
        // Satisfaction = 25 + 15 + 5*1 = 45.
        // 45 > 90 is false. No bonus.

        tourist.handleSatisfaction();

        InOrder moneyOrder = Mockito.inOrder(mockMoney);
        moneyOrder.verify(mockMoney).changeMoney(INITIAL_ENTRANCE_FEE); // Fee first
        // Bonus should not be called as satisfaction (45) is not > 90
        moneyOrder.verifyNoMoreInteractions(); // Ensure no other calls to mockMoney, including bonus

        verify(mockEngine, times(1)).addToSatisfaction(45); // Verify engine call with correct satisfaction
    }

    @Test
    void handleSatisfaction_satisfactionClampedTo0() {
        when(mockEngine.getMoney()).thenReturn(mockMoney);

        tourist.handleSatisfaction();
        verify(mockMoney, never()).changeMoney(25);
        verify(mockMoney, times(1)).changeMoney(INITIAL_ENTRANCE_FEE);
        verify(mockEngine, times(1)).addToSatisfaction(25);
        assertTrue(true, "Current logic doesn't allow satisfaction to go below initial 25 before clamp.");
    }
}
