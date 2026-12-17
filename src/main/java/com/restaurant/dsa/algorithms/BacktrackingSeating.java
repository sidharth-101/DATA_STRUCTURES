package com.restaurant.dsa.algorithms;

import com.restaurant.dsa.models.Reservation;
import com.restaurant.dsa.models.TableNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Phase 4: Basic Algorithmic Problem Solving (CLO3)
 * BACKTRACKING TECHNIQUE: Constraint-Satisfaction Table Seating Arrangement.
 * 
 * Problem Statement:
 * Given N customer parties and M restaurant tables with spatial & category constraints:
 * 1. Table Capacity Constraint: Table capacity >= Party Size.
 * 2. VIP Constraint: VIP parties must receive VIP Lounge or Window seating.
 * 3. Non-Adjacent Conflict Constraint: Large celebratory parties (> 5 guests)
 *    must not be seated at tables adjacent to intimate couple tables.
 * 
 * Backtracking Search:
 * Explores state space tree, tests constraints at each step, and backtracks on failure.
 * Time Complexity: O(M^N) worst-case (pruned heavily by constraints). Space: O(N).
 */
public class BacktrackingSeating {

    public static class SeatingAssignmentResult {
        public boolean isSolved;
        public Map<Integer, Integer> partyToTableMap; // ReservationID -> TableID
        public List<String> explorationTrace;
        public int totalBacktracks;
        public int statesExplored;

        public SeatingAssignmentResult() {
            this.isSolved = false;
            this.partyToTableMap = new HashMap<>();
            this.explorationTrace = new ArrayList<>();
            this.totalBacktracks = 0;
            this.statesExplored = 0;
        }
    }

    /**
     * Solves the Constraint Seating Problem via Backtracking.
     */
    public static SeatingAssignmentResult solveSeating(List<Reservation> parties, List<TableNode> tables, int[][] adjacencyMatrix) {
        SeatingAssignmentResult result = new SeatingAssignmentResult();
        if (parties == null || tables == null || parties.isEmpty() || tables.isEmpty()) {
            return result;
        }

        boolean[] tableOccupied = new boolean[tables.size()];
        int[] assignment = new int[parties.size()]; // party index -> table index
        for (int i = 0; i < parties.size(); i++) assignment[i] = -1;

        result.explorationTrace.add("INIT: Starting Backtracking Seating Solver with " + parties.size() + " parties and " + tables.size() + " tables.");

        boolean success = backtrack(0, parties, tables, adjacencyMatrix, tableOccupied, assignment, result);
        result.isSolved = success;

        if (success) {
            for (int pIdx = 0; pIdx < parties.size(); pIdx++) {
                int tIdx = assignment[pIdx];
                result.partyToTableMap.put(parties.get(pIdx).getReservationId(), tables.get(tIdx).getTableId());
            }
            result.explorationTrace.add(String.format("SUCCESS: All %d parties seated cleanly with %d total states explored and %d backtracks.",
                    parties.size(), result.statesExplored, result.totalBacktracks));
        } else {
            result.explorationTrace.add("FAILED: No valid conflict-free seating arrangement exists for the given constraints.");
        }

        return result;
    }

    private static boolean backtrack(int partyIndex, List<Reservation> parties, List<TableNode> tables, 
                                     int[][] adjacencyMatrix, boolean[] tableOccupied, int[] assignment, 
                                     SeatingAssignmentResult result) {
        // Base Case: All parties have been assigned!
        if (partyIndex == parties.size()) {
            return true;
        }

        Reservation party = parties.get(partyIndex);

        // Try assigning to each available table
        for (int tIdx = 0; tIdx < tables.size(); tIdx++) {
            result.statesExplored++;
            TableNode table = tables.get(tIdx);

            if (!tableOccupied[tIdx] && isValidAssignment(party, table, tIdx, partyIndex, parties, tables, adjacencyMatrix, assignment)) {
                // Choose table (Make move)
                tableOccupied[tIdx] = true;
                assignment[partyIndex] = tIdx;
                result.explorationTrace.add(String.format("TRY: Assigning Party [%s #%d, Guests: %d%s] -> Table [T%02d: %s (%s, Cap: %d)]",
                        party.getCustomerName(), party.getReservationId(), party.getPartySize(), 
                        party.isVip() ? ", VIP" : "", table.getTableId(), table.getTableName(), table.getZone(), table.getCapacity()));

                // Recurse to next party
                if (backtrack(partyIndex + 1, parties, tables, adjacencyMatrix, tableOccupied, assignment, result)) {
                    return true;
                }

                // Backtrack (Undo move)
                tableOccupied[tIdx] = false;
                assignment[partyIndex] = -1;
                result.totalBacktracks++;
                result.explorationTrace.add(String.format("BACKTRACK: Removing Party [%s #%d] from Table [T%02d] (dead-end detected downstream)",
                        party.getCustomerName(), party.getReservationId(), table.getTableId()));
            }
        }

        return false;
    }

    /**
     * Constraint Validation Function
     */
    private static boolean isValidAssignment(Reservation party, TableNode table, int tableIdx, int currentPartyIdx,
                                             List<Reservation> parties, List<TableNode> tables, 
                                             int[][] adjacencyMatrix, int[] assignment) {
        // 1. Capacity Constraint
        if (party.getPartySize() > table.getCapacity()) {
            return false;
        }

        // 2. VIP Requirement Constraint
        if (party.isVip()) {
            boolean isVipZone = table.getZone().equalsIgnoreCase("VIP_LOUNGE");
            boolean isWindow = table.isWindowSeat();
            if (!isVipZone && !isWindow) {
                return false; // VIP party must have VIP Lounge or Window table
            }
        }

        // 3. Adjacency Conflict Constraint: Large groups (> 4 guests) should not be adjacent to 2-person couples
        if (party.getPartySize() >= 5) {
            for (int prevPartyIdx = 0; prevPartyIdx < currentPartyIdx; prevPartyIdx++) {
                int prevTableIdx = assignment[prevPartyIdx];
                if (prevTableIdx != -1 && parties.get(prevPartyIdx).getPartySize() <= 2) {
                    // Check if adjacent in floor graph
                    if (adjacencyMatrix != null && adjacencyMatrix[tableIdx][prevTableIdx] > 0) {
                        return false; // Adjacent noise conflict!
                    }
                }
            }
        }

        return true;
    }
}
