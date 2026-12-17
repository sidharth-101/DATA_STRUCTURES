package com.restaurant.dsa.linear;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Phase 1: Linear Data Structures Implementation (CLO1)
 * A custom generic Doubly Linked List for dynamic reservation record storage.
 * Implements basic operations: Insert (head, tail, sorted), Delete, Search, and Traversal.
 */
public class CustomLinkedList<T> implements Serializable {

    public static class Node<T> implements Serializable {
        public T data;
        public Node<T> prev;
        public Node<T> next;

        public Node(T data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public CustomLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Inserts an element at the front (head) of the linked list. Time Complexity: O(1)
     */
    public void insertFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    /**
     * Inserts an element at the end (tail) of the linked list. Time Complexity: O(1)
     */
    public void insertLast(T data) {
        Node<T> newNode = new Node<>(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    /**
     * Inserts an element maintaining ascending order using Comparable. Time Complexity: O(n)
     */
    @SuppressWarnings("unchecked")
    public void insertSorted(T data) {
        if (!(data instanceof Comparable)) {
            insertLast(data);
            return;
        }

        Comparable<T> comp = (Comparable<T>) data;
        if (isEmpty() || comp.compareTo(head.data) <= 0) {
            insertFirst(data);
            return;
        }

        if (comp.compareTo(tail.data) >= 0) {
            insertLast(data);
            return;
        }

        Node<T> current = head;
        while (current.next != null && comp.compareTo(current.next.data) > 0) {
            current = current.next;
        }

        Node<T> newNode = new Node<>(data);
        newNode.next = current.next;
        newNode.prev = current;
        if (current.next != null) {
            current.next.prev = newNode;
        }
        current.next = newNode;
        size++;
    }

    /**
     * Deletes the first node (head). Time Complexity: O(1)
     */
    public T deleteFirst() {
        if (isEmpty()) return null;
        T removedData = head.data;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        return removedData;
    }

    /**
     * Deletes the last node (tail). Time Complexity: O(1)
     */
    public T deleteLast() {
        if (isEmpty()) return null;
        T removedData = tail.data;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        return removedData;
    }

    /**
     * Deletes the first node that satisfies the given predicate. Time Complexity: O(n)
     */
    public boolean deleteIf(Predicate<T> predicate) {
        Node<T> current = head;
        while (current != null) {
            if (predicate.test(current.data)) {
                if (current == head) {
                    deleteFirst();
                } else if (current == tail) {
                    deleteLast();
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                    size--;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Searches for a node matching the predicate and returns its data. Time Complexity: O(n)
     */
    public T search(Predicate<T> predicate) {
        Node<T> current = head;
        while (current != null) {
            if (predicate.test(current.data)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    /**
     * Traverses the linked list from head to tail and returns elements in a list. Time Complexity: O(n)
     */
    public List<T> traverseForward() {
        List<T> list = new ArrayList<>();
        Node<T> current = head;
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }
        return list;
    }

    /**
     * Traverses the linked list from tail to head (Reverse Traversal). Time Complexity: O(n)
     */
    public List<T> traverseBackward() {
        List<T> list = new ArrayList<>();
        Node<T> current = tail;
        while (current != null) {
            list.add(current.data);
            current = current.prev;
        }
        return list;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public Node<T> getHead() {
        return head;
    }

    public Node<T> getTail() {
        return tail;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
}
