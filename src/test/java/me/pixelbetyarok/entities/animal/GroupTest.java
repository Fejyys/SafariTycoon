package me.pixelbetyarok.entities.animal;

import me.pixelbetyarok.core.Engine;
import me.pixelbetyarok.util.Decision;
import me.pixelbetyarok.world.Point;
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

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class GroupTest {
    @Mock
    private Animal mockAnimal1;
    @Mock
    private Animal mockAnimal2;
    @Mock
    private Engine mockEngine;

    private MockedStatic<Engine> engineStatic;

    @BeforeEach
    void setUp() {
        engineStatic = Mockito.mockStatic(Engine.class);
        engineStatic.when(Engine::getInstance).thenReturn(mockEngine);
    }

    @AfterEach
    void tearDown() {
        engineStatic.close();
    }

    @Test
    void testAddAnimal() throws Exception {
        Group group = new Group(mockAnimal1);
        // initial animal added
        Field animalsField = Group.class.getDeclaredField("animals");
        animalsField.setAccessible(true);
        List<?> list = (List<?>) animalsField.get(group);
        assertEquals(1, list.size());
        // adding same animal again should not increase size
        group.addAnimal(mockAnimal1);
        assertEquals(1, list.size());
        // adding new animal
        group.addAnimal(mockAnimal2);
        assertEquals(2, list.size());
    }

    @Test
    void testRemoveAnimal() throws Exception {
        Group group = new Group(mockAnimal1);
        Field animalsField = Group.class.getDeclaredField("animals");
        animalsField.setAccessible(true);
        List<?> list = (List<?>) animalsField.get(group);
        assertEquals(1, list.size());
        // remove the only animal
        group.removeAnimal(mockAnimal1);
        assertEquals(0, list.size());
        // should notify engine of removed group
        verify(mockEngine).addToRemovedGroups(group);
    }

    @Test
    void testSubsumeGroup() throws Exception {
        Group group1 = new Group(mockAnimal1);
        Group group2 = new Group(mockAnimal2);
        // ensure group1 id < group2 id
        assertTrue(group1.getId() < group2.getId());
        // subsume group2 into group1
        group1.subsumeGroup(group2);
        Field animalsField = Group.class.getDeclaredField("animals");
        animalsField.setAccessible(true);
        List<?> list1 = (List<?>) animalsField.get(group1);
        List<?> list2 = (List<?>) animalsField.get(group2);
        // group1 should have both animals, group2 empty
        assertEquals(2, list1.size());
        assertEquals(0, list2.size());
        // engine should be notified of removed group2 twice (once from removeAnimal and once from subsumeGroup)
        verify(mockEngine, times(2)).addToRemovedGroups(group2);
    }

    @Test
    void testRememberMemory() throws Exception {
        Group group = new Group(mockAnimal1);
        Point food = new Point(5, 5);
        Point water = new Point(2, 3);
        group.rememberFood(food);
        group.rememberWater(water);
        // access memories via reflection
        Field foodField = Group.class.getDeclaredField("foodMemory");
        Field waterField = Group.class.getDeclaredField("waterMemory");
        foodField.setAccessible(true);
        waterField.setAccessible(true);
        Object foodMem = foodField.get(group);
        Object waterMem = waterField.get(group);
        // both are SetStack<Point>
        // invoke pop() to retrieve last pushed
        Point poppedFood = (Point) foodMem.getClass().getMethod("pop").invoke(foodMem);
        Point poppedWater = (Point) waterMem.getClass().getMethod("pop").invoke(waterMem);
        assertEquals(food, poppedFood);
        assertEquals(water, poppedWater);
    }

    @Test
    void testAddDecisionPriority() throws Exception {
        Group group = new Group(mockAnimal1);
        // initial action is WANDER (priority 4)
        // add higher priority decision HUNGER (priority 2)
        group.addDecision(Decision.HUNGER);
        Field actionField = Group.class.getDeclaredField("currentAction");
        actionField.setAccessible(true);
        Decision action = (Decision) actionField.get(group);
        assertEquals(Decision.HUNGER, action);
        // adding lower priority decision REST (priority 3) should not override
        group.addDecision(Decision.REST);
        action = (Decision) actionField.get(group);
        assertEquals(Decision.HUNGER, action);
    }
}
