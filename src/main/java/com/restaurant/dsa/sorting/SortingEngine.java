package com.restaurant.dsa.sorting;

import com.restaurant.dsa.models.Reservation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Phase 3: Searching and Sorting Operations (CLO2)
 * Implementation of Merge Sort, Quick Sort, and Insertion Sort with metrics & comparison tracking.
 */
public class SortingEngine {

    public static class SortMetrics {
        public String algorithm;
        public int comparisons;
        public int swapsOrMoves;
        public long executionTimeNanos;
        public String timeComplexityBest;
        public String timeComplexityAvg;
        public String timeComplexityWorst;
        public String spaceComplexity;
        public boolean isStable;

        public SortMetrics(String algorithm, String best, String avg, String worst, String space, boolean stable) {
            this.algorithm = algorithm;
            this.comparisons = 0;
            this.swapsOrMoves = 0;
            this.executionTimeNanos = 0;
            this.timeComplexityBest = best;
            this.timeComplexityAvg = avg;
            this.timeComplexityWorst = worst;
            this.spaceComplexity = space;
            this.isStable = stable;
        }
    }

    public static class SortStep {
        public String description;
        public List<Integer> currentArrayStateIds; // Array of IDs in current order

        public SortStep(String description, Reservation[] arr) {
            this.description = description;
            this.currentArrayStateIds = new ArrayList<>();
            for (Reservation r : arr) {
                this.currentArrayStateIds.add(r.getReservationId());
            }
        }
    }

    // ==========================================
    // 1. QUICK SORT (O(n log n) average, in-place)
    // ==========================================
    public static SortMetrics quickSort(Reservation[] array, Comparator<Reservation> comparator, List<SortStep> stepCollector) {
        SortMetrics metrics = new SortMetrics("Quick Sort", "O(n log n)", "O(n log n)", "O(n^2)", "O(log n)", false);
        long start = System.nanoTime();

        if (array != null && array.length > 1) {
            quickSortRecursive(array, 0, array.length - 1, comparator, metrics, stepCollector);
        }

        metrics.executionTimeNanos = System.nanoTime() - start;
        return metrics;
    }

    private static void quickSortRecursive(Reservation[] array, int low, int high, Comparator<Reservation> comparator, 
                                           SortMetrics metrics, List<SortStep> stepCollector) {
        if (low < high) {
            int pivotIndex = partition(array, low, high, comparator, metrics, stepCollector);
            quickSortRecursive(array, low, pivotIndex - 1, comparator, metrics, stepCollector);
            quickSortRecursive(array, pivotIndex + 1, high, comparator, metrics, stepCollector);
        }
    }

    private static int partition(Reservation[] array, int low, int high, Comparator<Reservation> comparator, 
                                 SortMetrics metrics, List<SortStep> stepCollector) {
        Reservation pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            metrics.comparisons++;
            if (comparator.compare(array[j], pivot) <= 0) {
                i++;
                swap(array, i, j, metrics);
            }
        }
        swap(array, i + 1, high, metrics);

        if (stepCollector != null) {
            stepCollector.add(new SortStep("Partitioned around pivot #" + pivot.getReservationId(), array));
        }

        return i + 1;
    }

    // ==========================================
    // 2. MERGE SORT (O(n log n) guaranteed, stable)
    // ==========================================
    public static SortMetrics mergeSort(Reservation[] array, Comparator<Reservation> comparator, List<SortStep> stepCollector) {
        SortMetrics metrics = new SortMetrics("Merge Sort", "O(n log n)", "O(n log n)", "O(n log n)", "O(n)", true);
        long start = System.nanoTime();

        if (array != null && array.length > 1) {
            mergeSortRecursive(array, 0, array.length - 1, comparator, metrics, stepCollector);
        }

        metrics.executionTimeNanos = System.nanoTime() - start;
        return metrics;
    }

    private static void mergeSortRecursive(Reservation[] array, int left, int right, Comparator<Reservation> comparator, 
                                           SortMetrics metrics, List<SortStep> stepCollector) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortRecursive(array, left, mid, comparator, metrics, stepCollector);
            mergeSortRecursive(array, mid + 1, right, comparator, metrics, stepCollector);
            merge(array, left, mid, right, comparator, metrics, stepCollector);
        }
    }

    private static void merge(Reservation[] array, int left, int mid, int right, Comparator<Reservation> comparator, 
                              SortMetrics metrics, List<SortStep> stepCollector) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Reservation[] L = new Reservation[n1];
        Reservation[] R = new Reservation[n2];

        System.arraycopy(array, left, L, 0, n1);
        System.arraycopy(array, mid + 1, R, 0, n2);

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            metrics.comparisons++;
            if (comparator.compare(L[i], R[j]) <= 0) {
                array[k] = L[i];
                i++;
            } else {
                array[k] = R[j];
                j++;
            }
            metrics.swapsOrMoves++;
            k++;
        }

        while (i < n1) {
            array[k] = L[i];
            i++;
            k++;
            metrics.swapsOrMoves++;
        }

        while (j < n2) {
            array[k] = R[j];
            j++;
            k++;
            metrics.swapsOrMoves++;
        }

        if (stepCollector != null) {
            stepCollector.add(new SortStep("Merged sub-arrays [" + left + ".." + mid + "] and [" + (mid + 1) + ".." + right + "]", array));
        }
    }

    // ==========================================
    // 3. INSERTION SORT (O(n) best-case, adaptive)
    // ==========================================
    public static SortMetrics insertionSort(Reservation[] array, Comparator<Reservation> comparator, List<SortStep> stepCollector) {
        SortMetrics metrics = new SortMetrics("Insertion Sort", "O(n)", "O(n^2)", "O(n^2)", "O(1)", true);
        long start = System.nanoTime();

        if (array != null) {
            for (int i = 1; i < array.length; i++) {
                Reservation key = array[i];
                int j = i - 1;

                while (j >= 0) {
                    metrics.comparisons++;
                    if (comparator.compare(array[j], key) > 0) {
                        array[j + 1] = array[j];
                        metrics.swapsOrMoves++;
                        j--;
                    } else {
                        break;
                    }
                }
                array[j + 1] = key;

                if (stepCollector != null) {
                    stepCollector.add(new SortStep("Inserted #" + key.getReservationId() + " at index " + (j + 1), array));
                }
            }
        }

        metrics.executionTimeNanos = System.nanoTime() - start;
        return metrics;
    }

    private static void swap(Reservation[] array, int i, int j, SortMetrics metrics) {
        if (i != j) {
            Reservation temp = array[i];
            array[i] = array[j];
            array[j] = temp;
            metrics.swapsOrMoves++;
        }
    }

    // Standard comparators
    public static final Comparator<Reservation> BY_TIME = Comparator.comparingInt(Reservation::getTimeInMinutes);
    public static final Comparator<Reservation> BY_PARTY_SIZE = (r1, r2) -> Integer.compare(r2.getPartySize(), r1.getPartySize()); // Descending
    public static final Comparator<Reservation> BY_BILL = (r1, r2) -> Double.compare(r2.getBillAmount(), r1.getBillAmount()); // Descending
    public static final Comparator<Reservation> BY_ID = Comparator.comparingInt(Reservation::getReservationId);
}
