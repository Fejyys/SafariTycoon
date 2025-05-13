package me.pixelbetyarok.util;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

/**
 * A set-like collection that stores one instance of each class type.
 * Useful for tracking unique classes of objects, such as different animal types seen by tourists.
 *
 * @param <T> The base type of objects stored in this collection
 */
public class ClassSet<T> implements Serializable {
    private final Map<Class<? extends T>, T> map = new HashMap<>();

    /**
     * Adds an object to this collection if its class is not already present.
     *
     * @param obj The object to add
     * @return true if the object was added (class not already present), false otherwise
     */
    @SuppressWarnings("unchecked")
    public boolean add(T obj) {
        return map.putIfAbsent((Class<? extends T>) obj.getClass(), obj) == null;
    }

    /**
     * Checks if this collection contains an object of the specified class.
     *
     * @param clazz The class to check for
     * @return true if the collection contains an object of the specified class, false otherwise
     */
    public boolean contains(Class<? extends T> clazz) {
        return map.containsKey(clazz);
    }

    /**
     * Gets the object of the specified class from this collection.
     *
     * @param clazz The class of the object to retrieve
     * @return The object of the specified class, or null if not present
     */
    public T get(Class<? extends T> clazz) {
        return map.get(clazz);
    }

    /**
     * Gets all objects in this collection.
     *
     * @return A collection of all objects
     */
    public Collection<T> values() {
        return map.values();
    }

    /**
     * Gets the number of different classes stored in this collection.
     *
     * @return The number of entries in the collection
     */
    public int size() {
        return map.size();
    }

    @Override
    public String toString() {
        return "ClassSet{" + map.values().stream().map(Object::toString).collect(Collectors.joining(",")) + "}";
    }
}