package me.pixelbetyarok.util;

import java.io.Serializable;
import java.util.HashSet;
import java.util.LinkedList;

public class SetStack<T> implements Serializable {
    private final LinkedList<T> front;
    private final HashSet<T> back;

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
        else if(!front.isEmpty() && !front.peek().equals(value))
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
        return "SetStack{front=" + front + ", back=" + back + "}";
    }
}
