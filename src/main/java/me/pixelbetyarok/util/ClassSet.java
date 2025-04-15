package me.pixelbetyarok.util;

import java.io.Serializable;
import java.util.*;

public class ClassSet<T> implements Serializable {
    private final Map<Class<? extends T>, T> map = new HashMap<>();

    public boolean add(T obj) {
        return map.putIfAbsent((Class<? extends T>) obj.getClass(), obj) == null;
    }

    public boolean contains(Class<? extends T> clazz) {
        return map.containsKey(clazz);
    }

    public T get(Class<? extends T> clazz) {
        return map.get(clazz);
    }

    public Collection<T> values() {
        return map.values();
    }

    public int size() {
        return map.size();
    }

    @Override
    public String toString() {
        return map.values().toString();
    }
}