package com.restaurant.dsa.models;

import java.io.Serializable;

/**
 * Represents a menu item in the hierarchical menu binary tree and for DP meal optimization.
 */
public class MenuItem implements Serializable {
    private int itemId;
    private String name;
    private String category;    // e.g., "Starters", "Main Course", "Desserts", "Beverages"
    private double price;       // Cost of the item
    private int satisfactionScore; // Rating / Utility value (1-100) for DP Knapsack problem
    private int calories;

    public MenuItem(int itemId, String name, String category, double price, int satisfactionScore, int calories) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.satisfactionScore = satisfactionScore;
        this.calories = calories;
    }

    public int getItemId() { return itemId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getSatisfactionScore() { return satisfactionScore; }
    public int getCalories() { return calories; }

    @Override
    public String toString() {
        return String.format("#%d %-22s | Cat: %-11s | $%-6.2f | Score: %2d | %d kcal",
                itemId, name, category, price, satisfactionScore, calories);
    }

    public String toJson() {
        return String.format("{\"id\":%d,\"name\":\"%s\",\"category\":\"%s\",\"price\":%.2f,\"score\":%d,\"calories\":%d}",
                itemId, name.replace("\"", "\\\""), category, price, satisfactionScore, calories);
    }
}
