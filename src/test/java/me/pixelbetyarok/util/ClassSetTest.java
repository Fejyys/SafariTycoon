package me.pixelbetyarok.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

class ClassSetTest {

    private ClassSet<TestParent> classSet;

    @BeforeEach
    void setUp() {
        classSet = new ClassSet<>();
    }

    @Test
    void testAdd() {
        TestChild1 child1 = new TestChild1();
        assertTrue(classSet.add(child1));

        TestChild1 anotherChild1 = new TestChild1();
        assertFalse(classSet.add(anotherChild1));

        TestChild2 child2 = new TestChild2();
        assertTrue(classSet.add(child2));
    }

    @Test
    void testContains() {
        assertFalse(classSet.contains(TestChild1.class));

        TestChild1 child1 = new TestChild1();
        classSet.add(child1);
        assertTrue(classSet.contains(TestChild1.class));

        assertFalse(classSet.contains(TestChild2.class));
    }

    @Test
    void testGet() {
        assertNull(classSet.get(TestChild1.class));

        TestChild1 child1 = new TestChild1();
        classSet.add(child1);
        assertEquals(child1, classSet.get(TestChild1.class));

        assertNull(classSet.get(TestChild2.class));
    }

    @Test
    void testValues() {
        Collection<TestParent> values = classSet.values();
        assertEquals(0, values.size());

        TestChild1 child1 = new TestChild1();
        TestChild2 child2 = new TestChild2();
        classSet.add(child1);
        classSet.add(child2);
        
        values = classSet.values();
        assertEquals(2, values.size());
        assertTrue(values.contains(child1));
        assertTrue(values.contains(child2));
    }

    @Test
    void testSize() {
        assertEquals(0, classSet.size());

        classSet.add(new TestChild1());
        assertEquals(1, classSet.size());
        
        classSet.add(new TestChild2());
        assertEquals(2, classSet.size());

        classSet.add(new TestChild1());
        assertEquals(2, classSet.size());
    }

    @Test
    void testToString() {
        assertEquals("ClassSet{}", classSet.toString());

        TestChild1 child1 = new TestChild1();
        classSet.add(child1);
        assertEquals("ClassSet{" + child1 + "}", classSet.toString());

        TestChild2 child2 = new TestChild2();
        classSet.add(child2);
        String result = classSet.toString();
        assertTrue(result.startsWith("ClassSet{"));
        assertTrue(result.endsWith("}"));
        assertTrue(result.contains(child1.toString()));
        assertTrue(result.contains(child2.toString()));
        assertTrue(result.contains(",") || result.length() == ("ClassSet{" + child1 + child2 + "}").length());
    }

    private static abstract class TestParent {}
    private static class TestChild1 extends TestParent {}
    private static class TestChild2 extends TestParent {}
}
