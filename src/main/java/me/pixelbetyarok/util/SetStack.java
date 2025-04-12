package me.pixelbetyarok.util;

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

public class SetStack<T>{
    private Stack<T> front;
    private HashSet<T> back;

    public SetStack()
    {
        front = new Stack<>();
        back = new HashSet<>();
    }

    public T peek()
    {
        return front.peek();
    }

    public void push(T value)
    {
        if(!back.contains(value))
        {
            front.push(value);
            back.add(value);
        }
    }

    public T pop()
    {
        if(!front.isEmpty())
        {

            T value = front.pop();
            back.remove(value);
            return value;
        }
        return null;
    }

    public String toString() {
        return "front: " + front.toString() + "\nback: " + back.toString();
    }
}
