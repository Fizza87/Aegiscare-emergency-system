package com.aegiscare.datastructures;
public class LinkedQueue<T> {

    private QueueNode<T> front; // the next patient to be treated
    private QueueNode<T> rear;  // the last patient who arrived
    private int size;

    public LinkedQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    /** Adds a new patient to the back of the line. O(1) */
    public void enqueue(T item) {
        QueueNode<T> newNode = new QueueNode<>(item);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /** Removes and returns the patient who has been waiting longest. O(1) */
    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null; // queue became empty
        }
        size--;
        return data;
    }

    /** Looks at who is next without removing them. O(1) */
    public T peek() {
        return isEmpty() ? null : front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    /** Returns a snapshot array of everyone currently waiting, in order, without modifying the queue. */
    @SuppressWarnings("unchecked")
    public T[] toArray(T[] template) {

        T[] result = (T[]) java.lang.reflect.Array.newInstance(
                template.getClass().getComponentType(), size);

        QueueNode<T> current = front;
        int i = 0;
        while (current != null) {
            result[i++] = current.data;
            current = current.next;
        }
        return result;
    }
}