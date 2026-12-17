package com.restaurant.dsa.hierarchical;

import com.restaurant.dsa.models.MenuItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Phase 2: Hierarchical and Graph Structures (CLO2)
 * Binary Tree implementation for structured restaurant menu storage.
 * Supports Pre-order, In-order, and Post-order Traversals.
 */
public class MenuBinaryTree implements Serializable {

    public static class TreeNode implements Serializable {
        public int id;
        public String label;
        public MenuItem item; // Non-null for leaf dish items
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int id, String label, MenuItem item) {
            this.id = id;
            this.label = label;
            this.item = item;
            this.left = null;
            this.right = null;
        }

        public boolean isLeaf() {
            return left == null && right == null;
        }

        @Override
        public String toString() {
            return label + (item != null ? " ($" + item.getPrice() + ")" : "");
        }
    }

    private TreeNode root;

    public MenuBinaryTree() {
        this.root = null;
    }

    public TreeNode getRoot() {
        return root;
    }

    public void setRoot(TreeNode root) {
        this.root = root;
    }

    /**
     * Builds a sample hierarchical restaurant menu tree.
     */
    public static MenuBinaryTree createSampleMenuTree() {
        MenuBinaryTree tree = new MenuBinaryTree();

        // Level 0 (Root)
        tree.root = new TreeNode(1, "Grand Menu", null);

        // Level 1: Food & Beverages
        tree.root.left = new TreeNode(2, "Food Delicacies", null);
        tree.root.right = new TreeNode(3, "Beverages & Drinks", null);

        // Level 2 (Food Subcategories)
        tree.root.left.left = new TreeNode(4, "Starters & Mains", null);
        tree.root.left.right = new TreeNode(5, "Specialty Desserts", null);

        // Level 2 (Drink Subcategories)
        tree.root.right.left = new TreeNode(6, "Hot Brews", null);
        tree.root.right.right = new TreeNode(7, "Artisan Cocktails", null);

        // Level 3 (Leaf Dishes with MenuItem data)
        tree.root.left.left.left = new TreeNode(8, "Crispy Calamari", 
                new MenuItem(101, "Crispy Calamari", "Starters", 14.50, 85, 380));
        tree.root.left.left.right = new TreeNode(9, "Truffle Ribeye Steak", 
                new MenuItem(102, "Truffle Ribeye Steak", "Main Course", 38.00, 98, 720));

        tree.root.left.right.left = new TreeNode(10, "Molten Lava Cake", 
                new MenuItem(103, "Molten Lava Cake", "Desserts", 11.50, 92, 450));
        tree.root.left.right.right = new TreeNode(11, "Classic Tiramisu", 
                new MenuItem(104, "Classic Tiramisu", "Desserts", 9.50, 88, 360));

        tree.root.right.left.left = new TreeNode(12, "Espresso Romano", 
                new MenuItem(105, "Espresso Romano", "Beverages", 4.50, 80, 15));
        tree.root.right.left.right = new TreeNode(13, "Matcha Green Latte", 
                new MenuItem(106, "Matcha Green Latte", "Beverages", 6.00, 84, 180));

        tree.root.right.right.left = new TreeNode(14, "Smoked Old Fashioned", 
                new MenuItem(107, "Smoked Old Fashioned", "Cocktails", 16.00, 95, 210));
        tree.root.right.right.right = new TreeNode(15, "Sparkling Berry Mocktail", 
                new MenuItem(108, "Sparkling Berry Mocktail", "Cocktails", 8.50, 82, 140));

        return tree;
    }

    /**
     * Pre-order Traversal: Root -> Left -> Right
     */
    public List<TreeNode> preorderTraversal() {
        List<TreeNode> result = new ArrayList<>();
        preorderRecursive(root, result);
        return result;
    }

    private void preorderRecursive(TreeNode node, List<TreeNode> result) {
        if (node == null) return;
        result.add(node);
        preorderRecursive(node.left, result);
        preorderRecursive(node.right, result);
    }

    /**
     * In-order Traversal: Left -> Root -> Right
     */
    public List<TreeNode> inorderTraversal() {
        List<TreeNode> result = new ArrayList<>();
        inorderRecursive(root, result);
        return result;
    }

    private void inorderRecursive(TreeNode node, List<TreeNode> result) {
        if (node == null) return;
        inorderRecursive(node.left, result);
        result.add(node);
        inorderRecursive(node.right, result);
    }

    /**
     * Post-order Traversal: Left -> Right -> Root
     */
    public List<TreeNode> postorderTraversal() {
        List<TreeNode> result = new ArrayList<>();
        postorderRecursive(root, result);
        return result;
    }

    private void postorderRecursive(TreeNode node, List<TreeNode> result) {
        if (node == null) return;
        postorderRecursive(node.left, result);
        postorderRecursive(node.right, result);
        result.add(node);
    }

    /**
     * Calculates height of the tree.
     */
    public int getHeight() {
        return calculateHeight(root);
    }

    private int calculateHeight(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(calculateHeight(node.left), calculateHeight(node.right));
    }

    /**
     * Counts total nodes in the tree.
     */
    public int countNodes() {
        return countNodesRecursive(root);
    }

    private int countNodesRecursive(TreeNode node) {
        if (node == null) return 0;
        return 1 + countNodesRecursive(node.left) + countNodesRecursive(node.right);
    }
}
