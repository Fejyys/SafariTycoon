package me.pixelbetyarok.util;

import java.io.Serializable;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.Stack;

public class SetStack<T> implements Serializable {
    private LinkedList<T> front;
    private HashSet<T> back;

    public SetStack()
    {
        front = new LinkedList<>();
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
            front.addFirst(value);
            back.add(value);
        }
        else if(!front.peek().equals(value))
        {
            front.remove(value);
            front.push(value);
        }
    }

    public T pop()
    {
        if(!front.isEmpty())
        {

            T value = front.pollFirst();
            back.remove(value);
            return value;
        }
        return null;
    }

    public String toString() {
        return "front: " + front.toString() + "\nback: " + back.toString();
    }
}
