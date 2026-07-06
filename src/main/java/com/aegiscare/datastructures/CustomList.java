package com.aegiscare.datastructures;

/**
 * CustomList.java
 *
 * A hand-written, generic, dynamically-resizing array list.
 * This is our OWN replacement for java.util.ArrayList so that
 * NO built-in Java Collections classes are used anywhere in the project.
 *
 * Used for: storing registered Users, and Treatment History records.
 */
public class CustomList<T> {

    private Object[] data;
    private int count;

    public CustomList() {
        data = new Object[8];   // starting capacity
        count = 0;
    }

    public void add(T item) {
        if (count == data.length) {
            grow();
        }
        data[count++] = item;
    }

    // Insert at the very front (useful for "most recent first" history display)
    public void addFirst(T item) {
        if (count == data.length) {
            grow();
        }
        for (int i = count; i > 0; i--) {
            data[i] = data[i - 1];
        }
        data[0] = item;
        count++;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Index " + index + " out of bounds for size " + count);
        }
        return (T) data[index];
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private void grow() {
        Object[] bigger = new Object[data.length * 2];
        for (int i = 0; i < data.length; i++) {
            bigger[i] = data[i];
        }
        data = bigger;
    }
}
