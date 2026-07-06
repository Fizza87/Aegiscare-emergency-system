package com.aegiscare.datastructures;

import com.aegiscare.model.Patient;

/**
 * EmergencyPriorityQueue.java
 *
 * A hand-written MAX-HEAP built on top of a plain array (no java.util.PriorityQueue!).
 * This is the "Priority Queue (Heap)" data structure required by the project.
 *
 * RULE: The patient with the HIGHEST severity is always at the top (index 0)
 * and will be treated first. If two patients have the SAME severity, the one
 * who arrived earlier (smaller arrivalOrder) wins -- this keeps things fair.
 *
 * How a binary heap works (quick refresher for the report):
 *  - It is stored as an array, but you can imagine it as a complete binary tree.
 *  - For any node at index i:
 *        left child index  = 2*i + 1
 *        right child index = 2*i + 2
 *        parent index      = (i - 1) / 2
 *  - "Heapify up" (used after insert) bubbles a new item UP until its parent
 *    has equal or higher priority.
 *  - "Heapify down" (used after removing the top) pushes an item DOWN until
 *    both its children have equal or lower priority.
 *  - Insert and remove are both O(log n).
 */
public class EmergencyPriorityQueue {

    private Patient[] heap;
    private int size;

    public EmergencyPriorityQueue() {
        heap = new Patient[16];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    /** Adds a new emergency patient into the heap in the correct position. O(log n) */
    public void insert(Patient patient) {
        if (size == heap.length) {
            grow();
        }
        heap[size] = patient;
        heapifyUp(size);
        size++;
    }

    /** Removes and returns the most urgent patient (highest severity, earliest arrival on a tie). O(log n) */
    public Patient extractMax() {
        if (isEmpty()) {
            return null;
        }
        Patient top = heap[0];
        size--;
        heap[0] = heap[size];
        heap[size] = null;
        if (size > 0) {
            heapifyDown(0);
        }
        return top;
    }

    /** Looks at (but does not remove) the most urgent patient. O(1) */
    public Patient peek() {
        return isEmpty() ? null : heap[0];
    }

    /**
     * Returns true if `a` should be treated BEFORE `b`.
     * Higher severity wins. If tied, whoever arrived first (smaller arrivalOrder) wins.
     */
    private boolean hasHigherPriority(Patient a, Patient b) {
        if (a.getSeverity() != b.getSeverity()) {
            return a.getSeverity() > b.getSeverity();
        }
        return a.getArrivalOrder() < b.getArrivalOrder();
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (hasHigherPriority(heap[index], heap[parent])) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int highest = index;

            if (left < size && hasHigherPriority(heap[left], heap[highest])) {
                highest = left;
            }
            if (right < size && hasHigherPriority(heap[right], heap[highest])) {
                highest = right;
            }
            if (highest == index) {
                break;
            }
            swap(index, highest);
            index = highest;
        }
    }

    private void swap(int i, int j) {
        Patient temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    private void grow() {
        Patient[] bigger = new Patient[heap.length * 2];
        for (int i = 0; i < heap.length; i++) {
            bigger[i] = heap[i];
        }
        heap = bigger;
    }

    /**
     * Returns a snapshot of all waiting emergency patients sorted from
     * most urgent to least urgent, WITHOUT modifying the real heap.
     * (Used only to display the list on screen.)
     */
    public Patient[] toSortedArray() {
        Patient[] copy = new Patient[size];
        for (int i = 0; i < size; i++) {
            copy[i] = heap[i];
        }
        // simple insertion sort on the small copy, purely for display purposes
        for (int i = 1; i < copy.length; i++) {
            Patient key = copy[i];
            int j = i - 1;
            while (j >= 0 && hasHigherPriority(key, copy[j])) {
                copy[j + 1] = copy[j];
                j--;
            }
            copy[j + 1] = key;
        }
        return copy;
    }
}
