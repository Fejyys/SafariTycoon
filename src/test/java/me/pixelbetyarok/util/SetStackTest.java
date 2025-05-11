package me.pixelbetyarok.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SetStackTest {

    private SetStack<String> stack;

    @BeforeEach
    void setUp() {
        stack = new SetStack<>();
    }

    @Test
    void testPeek() {
        assertNull(stack.peek());

        stack.push("first");
        assertEquals("first", stack.peek());
        
        stack.push("second");
        assertEquals("second", stack.peek());
    }

    @Test
    void testPush() {
        stack.push("first");
        assertEquals("first", stack.peek());

        stack.push("first");
        assertEquals("first", stack.peek());

        stack.push("second");
        assertEquals("second", stack.peek());
        
        stack.push("first");
        assertEquals("first", stack.peek());
    }

    @Test
    void testPop() {
        assertNull(stack.pop());

        stack.push("first");
        stack.push("second");
        assertEquals("second", stack.pop());
        assertEquals("first", stack.pop());

        assertNull(stack.pop());
        assertNull(stack.peek());

        stack.push("a");
        stack.push("b");
        stack.push("c");
        assertEquals("c", stack.pop());
        stack.push("d");
        assertEquals("d", stack.pop());
        assertEquals("b", stack.pop());
        assertEquals("a", stack.pop());
        assertNull(stack.pop());
    }

    @Test
    void testPushMovesToTop() {
        stack.push("first");
        stack.push("second");
        stack.push("third");
        assertEquals("third", stack.peek());
        
        stack.push("first");
        assertEquals("first", stack.peek());

        assertEquals("first", stack.pop());
        assertEquals("third", stack.pop());
        assertEquals("second", stack.pop());
    }

    @Test
    void testToString() {
        assertEquals("SetStack{front=[], back=[]}", stack.toString());

        stack.push("a");
        stack.push("b");
        
        String expected = "SetStack{front=[b, a], back=[a, b]}";
        String alternateExpected = "SetStack{front=[b, a], back=[b, a]}";
        
        String actual = stack.toString();
        assertTrue(actual.equals(expected) || actual.equals(alternateExpected),
                "Expected either " + expected + " or " + alternateExpected + " but got " + actual);
    }
}
