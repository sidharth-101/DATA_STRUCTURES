package com.restaurant.dsa.algorithms;

import com.restaurant.dsa.models.MenuItem;
import java.util.ArrayList;
import java.util.List;

/**
 * Phase 4: Basic Algorithmic Problem Solving (CLO3)
 * DYNAMIC PROGRAMMING TECHNIQUE: 0/1 Knapsack Combo Meal Optimizer.
 * 
 * Objective: Given a customer's budget limit W and a list of N artisan dishes,
 * select the subset of dishes that MAXIMIZES the total culinary satisfaction score
 * such that total cost <= budget.
 * 
 * Recurrence Relation:
 * DP[i][w] = DP[i-1][w]                                    if price[i-1] > w
 * DP[i][w] = max(DP[i-1][w], value[i-1] + DP[i-1][w - price[i-1]])  if price[i-1] <= w
 * 
 * Time Complexity: O(N * W). Space Complexity: O(N * W).
 */
public class DPMealOptimizer {

    public static class KnapsackResult {
        public List<MenuItem> selectedItems;
        public int maxSatisfactionScore;
        public double totalCost;
        public int budgetLimit;
        public int[][] dpTable;
        public List<String> decisionTrace;

        public KnapsackResult(int budgetLimit) {
            this.budgetLimit = budgetLimit;
            this.selectedItems = new ArrayList<>();
            this.decisionTrace = new ArrayList<>();
            this.maxSatisfactionScore = 0;
            this.totalCost = 0.0;
        }
    }

    /**
     * Solves the 0/1 Knapsack Combo Meal problem using bottom-up tabulation.
     * @param items List of available menu items
     * @param budgetInDollars Customer's budget ceiling
     */
    public static KnapsackResult optimizeMealCombo(List<MenuItem> items, int budgetInDollars) {
        KnapsackResult result = new KnapsackResult(budgetInDollars);
        if (items == null || items.isEmpty() || budgetInDollars <= 0) {
            return result;
        }

        int N = items.size();
        int W = budgetInDollars;
        int[][] dp = new int[N + 1][W + 1];

        // Fill DP Table
        for (int i = 1; i <= N; i++) {
            MenuItem item = items.get(i - 1);
            int price = (int) Math.round(item.getPrice());
            int score = item.getSatisfactionScore();

            for (int w = 0; w <= W; w++) {
                if (price > w) {
                    dp[i][w] = dp[i - 1][w]; // Cannot include item
                } else {
                    dp[i][w] = Math.max(dp[i - 1][w], score + dp[i - 1][w - price]);
                }
            }
        }

        result.maxSatisfactionScore = dp[N][W];
        result.dpTable = dp;

        // Backtrack to find the exact items selected
        int currW = W;
        for (int i = N; i > 0 && currW > 0; i--) {
            if (dp[i][currW] != dp[i - 1][currW]) {
                MenuItem included = items.get(i - 1);
                result.selectedItems.add(0, included); // prepend
                result.totalCost += included.getPrice();
                result.decisionTrace.add(String.format("SELECTED: %s ($%.2f, Score: %d pts) - Budget remaining: $%d",
                        included.getName(), included.getPrice(), included.getSatisfactionScore(), currW));
                currW -= (int) Math.round(included.getPrice());
            }
        }

        return result;
    }
}
