package com.restaurant.dsa.linear;

import java.io.Serializable;
import java.util.List;

/**
 * Phase 1: Linear Data Structures Implementation (CLO1)
 * A custom FIFO Queue implemented using a Linked List.
 * Applied for: Real-time Walk-in Customer Waiting List.
 */
public class CustomQueue<T> implements Serializable {
    private final CustomLinkedList<T> list;

    public CustomQueue() {
        this.list = new CustomLinkedList<>();
    }

    /**
     * Enqueues an element to the rear of the queue. Time Complexity: O(1)
     */
    public void enqueue(T item) {
        list.insertLast(item);
    }

    /**
     * Dequeues and returns the front element. Time Complexity: O(1)
     */
    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        return list.deleteFirst();
    }

    /**
     * Peeks at the front element without removing it. Time Complexity: O(1)
     */
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return list.getHead().data;
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.size();
    }

    /**
     * Traverses the queue elements from front to rear. Time Complexity: O(n)
     */
    public List<T> toList() {
        return list.traverseForward();
    }

    public void clear() {
        list.clear();
    }
}
