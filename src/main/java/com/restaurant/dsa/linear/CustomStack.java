package com.restaurant.dsa.linear;

import java.io.Serializable;
import java.util.List;

/**
 * Phase 1: Linear Data Structures Implementation (CLO1)
 * A custom LIFO Stack implemented using a Linked List.
 * Applied for: Reservation Cancellation History, Table Transfer History, and Undo Operations.
 */
public class CustomStack<T> implements Serializable {
    private final CustomLinkedList<T> list;

    public CustomStack() {
        this.list = new CustomLinkedList<>();
    }

    /**
     * Pushes an element onto the top of the stack. Time Complexity: O(1)
     */
    public void push(T item) {
        list.insertFirst(item);
    }

    /**
     * Pops and returns the top element from the stack. Time Complexity: O(1)
     */
    public T pop() {
        if (isEmpty()) {
            return null;
        }
        return list.deleteFirst();
    }

    /**
     * Peeks at the top element without removing it. Time Complexity: O(1)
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
     * Traverses the stack from top to bottom. Time Complexity: O(n)
     */
    public List<T> toList() {
        return list.traverseForward();
    }

    public void clear() {
        list.clear();
    }
}
