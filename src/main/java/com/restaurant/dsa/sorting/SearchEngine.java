package com.restaurant.dsa.sorting;

import com.restaurant.dsa.models.Reservation;
import java.util.List;

/**
 * Phase 3: Searching and Sorting Operations (CLO2)
 * Implementation of Linear Search and Binary Search with exact operation/comparison metrics.
 */
public class SearchEngine {

    public static class SearchResult<T> {
        public T foundItem;
        public int index;
        public int comparisonsCount;
        public long executionTimeNanos;
        public String algorithmUsed;

        public SearchResult(T foundItem, int index, int comparisonsCount, long executionTimeNanos, String algorithmUsed) {
            this.foundItem = foundItem;
            this.index = index;
            this.comparisonsCount = comparisonsCount;
            this.executionTimeNanos = executionTimeNanos;
            this.algorithmUsed = algorithmUsed;
        }
    }

    /**
     * Linear Search across an unsorted list of reservations by Customer Phone Number or Name.
     * Time Complexity: O(n) worst/average, O(1) best.
     */
    public static SearchResult<Reservation> linearSearchByPhone(List<Reservation> list, String phoneQuery) {
        long startTime = System.nanoTime();
        int comparisons = 0;

        for (int i = 0; i < list.size(); i++) {
            comparisons++;
            Reservation res = list.get(i);
            if (res.getPhone().equalsIgnoreCase(phoneQuery) || res.getCustomerName().equalsIgnoreCase(phoneQuery)) {
                long duration = System.nanoTime() - startTime;
                return new SearchResult<>(res, i, comparisons, duration, "Linear Search");
            }
        }

        long duration = System.nanoTime() - startTime;
        return new SearchResult<>(null, -1, comparisons, duration, "Linear Search");
    }

    /**
     * Binary Search on a sorted array of reservations by Confirmation ID.
     * Time Complexity: O(log n) worst/average, O(1) best.
     * Precondition: Array MUST be sorted by reservationId in ascending order.
     */
    public static SearchResult<Reservation> binarySearchById(Reservation[] sortedArray, int targetId) {
        long startTime = System.nanoTime();
        int comparisons = 0;
        int low = 0;
        int high = sortedArray.length - 1;

        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;
            int midId = sortedArray[mid].getReservationId();

            if (midId == targetId) {
                long duration = System.nanoTime() - startTime;
                return new SearchResult<>(sortedArray[mid], mid, comparisons, duration, "Binary Search");
            } else if (midId < targetId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        long duration = System.nanoTime() - startTime;
        return new SearchResult<>(null, -1, comparisons, duration, "Binary Search");
    }

    /**
     * Binary Search on a sorted array of reservations by Time (in minutes).
     */
    public static SearchResult<Reservation> binarySearchByTime(Reservation[] sortedByTimeArray, int targetTimeMinutes) {
        long startTime = System.nanoTime();
        int comparisons = 0;
        int low = 0;
        int high = sortedByTimeArray.length - 1;

        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;
            int midTime = sortedByTimeArray[mid].getTimeInMinutes();

            if (midTime == targetTimeMinutes) {
                long duration = System.nanoTime() - startTime;
                return new SearchResult<>(sortedByTimeArray[mid], mid, comparisons, duration, "Binary Search (Time)");
            } else if (midTime < targetTimeMinutes) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        long duration = System.nanoTime() - startTime;
        return new SearchResult<>(null, -1, comparisons, duration, "Binary Search (Time)");
    }
}
