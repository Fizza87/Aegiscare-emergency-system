package com.aegiscare.datastructures;

/**
 * QueueNode.java
 *
 * A single node in our hand-written Linked Queue.
 * Each node holds one piece of data and a pointer to the next node.
 */
public class QueueNode<T> {
    T data;
    QueueNode<T> next;

    public QueueNode(T data) {
        this.data = data;
        this.next = null;
    }
}
