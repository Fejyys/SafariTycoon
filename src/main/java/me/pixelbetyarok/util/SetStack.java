package me.pixelbetyarok.util;

import java.io.Serializable;
import java.util.HashSet;
import java.util.LinkedList;

/**
 * A stack-like data structure that ensures uniqueness of elements.
 * Elements are stored in both a stack (for order) and a set (for uniqueness checking).
 * If an element already in the stack is pushed again, it's moved to the top of the stack.
 *
 * @param <T> The type of elements stored in this stack
 */
public class SetStack<T> implements Serializable {
    private final LinkedList<T> front;
    private final HashSet<T> back;

    public SetStack() {
        front = new LinkedList<>();
        back = new HashSet<>();
    }

    /**
     * Returns the element at the top of the stack without removing it.
     *
     * @return The top element, or null if the stack is empty
     */
    public T peek() {
        return front.peek();
    }

    /**
     * Pushes an element onto the stack.
     * If the element is already in the stack, it is removed from its current position
     * and pushed to the top.
     *
     * @param value The element to push onto the stack
     */
    public void push(T value) {
        if(!back.contains(value)) {
            front.addFirst(value);
            back.add(value);
        }
        else if(!front.isEmpty() && !front.peek().equals(value)) {
            front.remove(value);
            front.push(value);
        }
    }

    /**
     * Removes and returns the element at the top of the stack.
     *
     * @return The top element, or null if the stack is empty
     */
    public T pop() {
        if(!front.isEmpty()) {
            T value = front.pollFirst();
            back.remove(value);
            return value;
        }
        return null;
    }

    public String toString() {
        return "SetStack{front=" + front + ", back=" + back + "}";
    }
}
