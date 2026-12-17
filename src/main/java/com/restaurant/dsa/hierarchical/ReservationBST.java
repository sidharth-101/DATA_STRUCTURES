package com.restaurant.dsa.hierarchical;

import com.restaurant.dsa.models.Reservation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Phase 2: Hierarchical and Graph Structures (CLO2)
 * Binary Search Tree (BST) for efficient O(log n) reservation lookups and sorted retrievals.
 */
public class ReservationBST implements Serializable {

    public static class BSTNode implements Serializable {
        public int key; // Reservation ID
        public Reservation data;
        public BSTNode left;
        public BSTNode right;

        public BSTNode(Reservation data) {
            this.key = data.getReservationId();
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    private BSTNode root;
    private int size;

    public ReservationBST() {
        this.root = null;
        this.size = 0;
    }

    public BSTNode getRoot() {
        return root;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    /**
     * Inserts a reservation into the BST. Time Complexity: O(log n) average, O(n) worst.
     */
    public void insert(Reservation reservation) {
        root = insertRecursive(root, reservation);
    }

    private BSTNode insertRecursive(BSTNode current, Reservation reservation) {
        if (current == null) {
            size++;
            return new BSTNode(reservation);
        }

        int newKey = reservation.getReservationId();
        if (newKey < current.key) {
            current.left = insertRecursive(current.left, reservation);
        } else if (newKey > current.key) {
            current.right = insertRecursive(current.right, reservation);
        } else {
            // Key already exists: update existing data
            current.data = reservation;
        }
        return current;
    }

    /**
     * Searches for a reservation by its ID. Time Complexity: O(log n) average.
     */
    public Reservation search(int reservationId) {
        BSTNode node = searchRecursive(root, reservationId);
        return node != null ? node.data : null;
    }

    private BSTNode searchRecursive(BSTNode current, int key) {
        if (current == null || current.key == key) {
            return current;
        }
        if (key < current.key) {
            return searchRecursive(current.left, key);
        }
        return searchRecursive(current.right, key);
    }

    /**
     * Deletes a reservation by ID from the BST. Time Complexity: O(log n) average.
     */
    public boolean delete(int reservationId) {
        int initialSize = size;
        root = deleteRecursive(root, reservationId);
        return size < initialSize;
    }

    private BSTNode deleteRecursive(BSTNode current, int key) {
        if (current == null) return null;

        if (key < current.key) {
            current.left = deleteRecursive(current.left, key);
        } else if (key > current.key) {
            current.right = deleteRecursive(current.right, key);
        } else {
            // Node found! Decrement size
            size--;

            // Case 1: Leaf node (no children)
            if (current.left == null && current.right == null) {
                return null;
            }
            // Case 2: One child (only right)
            if (current.left == null) {
                return current.right;
            }
            // Case 2: One child (only left)
            if (current.right == null) {
                return current.left;
            }
            // Case 3: Two children: Replace with inorder successor (min in right subtree)
            BSTNode minRight = findMinNode(current.right);
            current.key = minRight.key;
            current.data = minRight.data;
            // Delete the successor node from right subtree (and compensate size decrement)
            size++; // will be decremented in recursive delete
            current.right = deleteRecursive(current.right, minRight.key);
        }
        return current;
    }

    public Reservation findMin() {
        if (root == null) return null;
        return findMinNode(root).data;
    }

    private BSTNode findMinNode(BSTNode node) {
        BSTNode current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public Reservation findMax() {
        if (root == null) return null;
        BSTNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    /**
     * In-order Traversal returns elements in strictly ascending sorted key order.
     */
    public List<Reservation> inorderTraversal() {
        List<Reservation> result = new ArrayList<>();
        inorderRecursive(root, result);
        return result;
    }

    private void inorderRecursive(BSTNode current, List<Reservation> result) {
        if (current != null) {
            inorderRecursive(current.left, result);
            result.add(current.data);
            inorderRecursive(current.right, result);
        }
    }

    /**
     * Performs a range query: finds all reservations with ID between minId and maxId.
     */
    public List<Reservation> rangeQuery(int minId, int maxId) {
        List<Reservation> result = new ArrayList<>();
        rangeQueryRecursive(root, minId, maxId, result);
        return result;
    }

    private void rangeQueryRecursive(BSTNode current, int minId, int maxId, List<Reservation> result) {
        if (current == null) return;

        if (minId < current.key) {
            rangeQueryRecursive(current.left, minId, maxId, result);
        }
        if (minId <= current.key && current.key <= maxId) {
            result.add(current.data);
        }
        if (maxId > current.key) {
            rangeQueryRecursive(current.right, minId, maxId, result);
        }
    }

    public int getHeight() {
        return calculateHeight(root);
    }

    private int calculateHeight(BSTNode node) {
        if (node == null) return 0;
        return 1 + Math.max(calculateHeight(node.left), calculateHeight(node.right));
    }
}
