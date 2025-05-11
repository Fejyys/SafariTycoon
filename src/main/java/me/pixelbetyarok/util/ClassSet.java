package me.pixelbetyarok.util;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

public class ClassSet<T> implements Serializable {
    private final Map<Class<? extends T>, T> map = new HashMap<>();

    @SuppressWarnings("unchecked")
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
        return "ClassSet{" + map.values().stream().map(Object::toString).collect(Collectors.joining(",")) + "}";
    }
}