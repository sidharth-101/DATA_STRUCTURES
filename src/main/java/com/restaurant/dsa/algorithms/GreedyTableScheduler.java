package com.restaurant.dsa.algorithms;

import com.restaurant.dsa.models.Reservation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Phase 4: Basic Algorithmic Problem Solving (CLO3)
 * GREEDY TECHNIQUE: Interval Scheduling / Peak Slot Optimization.
 * 
 * Objective: Maximize the total number of non-overlapping dining reservations
 * accommodated on a specific premium table or private dining suite.
 * 
 * Algorithm: Greedy Activity Selection (Sort by End Time, select earliest finishing compatible booking).
 * Time Complexity: O(n log n) due to sorting. Space Complexity: O(n).
 */
public class GreedyTableScheduler {

    public static class ScheduleResult {
        public List<Reservation> acceptedReservations;
        public List<Reservation> rejectedReservations;
        public int totalDinersAccommodated;
        public double totalRevenue;
        public List<String> decisionLog;

        public ScheduleResult() {
            this.acceptedReservations = new ArrayList<>();
            this.rejectedReservations = new ArrayList<>();
            this.decisionLog = new ArrayList<>();
            this.totalDinersAccommodated = 0;
            this.totalRevenue = 0.0;
        }
    }

    /**
     * Solves the Interval Scheduling problem using Greedy Choice Property.
     */
    public static ScheduleResult scheduleOptimalSlots(List<Reservation> candidateRequests) {
        ScheduleResult result = new ScheduleResult();
        if (candidateRequests == null || candidateRequests.isEmpty()) {
            return result;
        }

        // Copy array for sorting
        Reservation[] sortedRequests = candidateRequests.toArray(new Reservation[0]);

        // Greedy Choice: Sort by Finish Time in ascending order
        Arrays.sort(sortedRequests, Comparator.comparingInt(Reservation::getEndTimeInMinutes));

        result.decisionLog.add("STEP 1: Sorted all candidate reservations by End Time (Earliest Deadline First).");

        int lastFinishTime = -1;

        for (Reservation req : sortedRequests) {
            int startTime = req.getTimeInMinutes();
            int endTime = req.getEndTimeInMinutes();

            if (startTime >= lastFinishTime) {
                // Compatible! Greedily accept
                result.acceptedReservations.add(req);
                result.totalDinersAccommodated += req.getPartySize();
                result.totalRevenue += req.getBillAmount();
                lastFinishTime = endTime;

                result.decisionLog.add(String.format("ACCEPTED: [%s #%d, Time: %s-%s (%dm), Party: %d] (No conflict, finishes at %02d:%02d)",
                        req.getCustomerName(), req.getReservationId(), req.getTimeSlot(), 
                        formatMinutes(endTime), req.getDurationMinutes(), req.getPartySize(), endTime / 60, endTime % 60));
            } else {
                // Conflict! Reject
                result.rejectedReservations.add(req);
                result.decisionLog.add(String.format("REJECTED: [%s #%d, Time: %s-%s] (Conflicts with active dining until %02d:%02d)",
                        req.getCustomerName(), req.getReservationId(), req.getTimeSlot(), 
                        formatMinutes(endTime), lastFinishTime / 60, lastFinishTime % 60));
            }
        }

        result.decisionLog.add(String.format("OPTIMAL SUMMARY: Accepted %d bookings out of %d candidates. Total Diners: %d, Projected Revenue: $%.2f",
                result.acceptedReservations.size(), candidateRequests.size(), result.totalDinersAccommodated, result.totalRevenue));

        return result;
    }

    private static String formatMinutes(int totalMins) {
        int h = (totalMins / 60) % 24;
        int m = totalMins % 60;
        return String.format("%02d:%02d", h, m);
    }
}
