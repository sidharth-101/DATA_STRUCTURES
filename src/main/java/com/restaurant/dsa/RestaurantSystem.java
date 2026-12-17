package com.restaurant.dsa;

import com.restaurant.dsa.algorithms.BacktrackingSeating;
import com.restaurant.dsa.algorithms.DPMealOptimizer;
import com.restaurant.dsa.algorithms.GreedyTableScheduler;
import com.restaurant.dsa.hierarchical.MenuBinaryTree;
import com.restaurant.dsa.hierarchical.ReservationBST;
import com.restaurant.dsa.hierarchical.RestaurantGraph;
import com.restaurant.dsa.linear.CustomLinkedList;
import com.restaurant.dsa.linear.CustomQueue;
import com.restaurant.dsa.linear.CustomStack;
import com.restaurant.dsa.linear.ExpressionEvaluator;
import com.restaurant.dsa.models.Customer;
import com.restaurant.dsa.models.MenuItem;
import com.restaurant.dsa.models.Reservation;
import com.restaurant.dsa.models.TableNode;
import com.restaurant.dsa.sorting.SearchEngine;
import com.restaurant.dsa.sorting.SortingEngine;

import java.util.*;

/**
 * Core Facade & Data Manager for the Restaurant Reservation System.
 * Bridges all 4 DSA Practical Phases for both Console CLI and Web Visualizer.
 */
public class RestaurantSystem {

    // Phase 1: Linear Structures
    private final CustomLinkedList<Reservation> activeReservationsList;
    private final CustomQueue<Customer> walkInWaitlist;
    private final CustomStack<String> actionUndoHistory;

    // Phase 2: Hierarchical & Graph Structures
    private final MenuBinaryTree menuTree;
    private final ReservationBST reservationBST;
    private final RestaurantGraph floorGraph;

    // Internal Data Lists
    private final List<MenuItem> menuItemsList;
    private final List<TableNode> tableNodesList;
    private int nextReservationId = 101;

    public RestaurantSystem() {
        this.activeReservationsList = new CustomLinkedList<>();
        this.walkInWaitlist = new CustomQueue<>();
        this.actionUndoHistory = new CustomStack<>();

        this.menuTree = MenuBinaryTree.createSampleMenuTree();
        this.reservationBST = new ReservationBST();
        this.floorGraph = RestaurantGraph.createStandardRestaurantLayout();

        this.menuItemsList = new ArrayList<>();
        this.tableNodesList = new ArrayList<>(Arrays.asList(floorGraph.getVertices()));

        initSampleData();
    }

    private void initSampleData() {
        // Collect leaf menu items from the binary tree
        List<MenuBinaryTree.TreeNode> inOrderNodes = menuTree.inorderTraversal();
        for (MenuBinaryTree.TreeNode node : inOrderNodes) {
            if (node.item != null) {
                menuItemsList.add(node.item);
            }
        }

        // Seed initial reservations (spanning different party sizes, times, and tables)
        addReservation(new Reservation(nextReservationId++, "Arthur Pendelton", "555-0101", 4, "18:00", 90, 1, 145.50, false));
        addReservation(new Reservation(nextReservationId++, "Sophia Loren", "555-0102", 2, "18:30", 60, 3, 85.00, true));
        addReservation(new Reservation(nextReservationId++, "Alexander Wright", "555-0103", 6, "19:00", 120, 4, 310.00, true));
        addReservation(new Reservation(nextReservationId++, "Elena Rostova", "555-0104", 3, "19:15", 75, 2, 115.00, false));
        addReservation(new Reservation(nextReservationId++, "Marcus Sterling", "555-0105", 2, "19:30", 60, 6, 92.50, false));
        addReservation(new Reservation(nextReservationId++, "Isabella Vance", "555-0106", 5, "20:00", 90, 5, 240.00, true));
        addReservation(new Reservation(nextReservationId++, "David Chen", "555-0107", 4, "20:30", 90, 7, 180.00, false));

        // Seed walk-in customers into Queue
        walkInWaitlist.enqueue(new Customer(201, "Liam Gallagher", "555-0201", "liam@example.com", 120, false));
        walkInWaitlist.enqueue(new Customer(202, "Clara Oswald", "555-0202", "clara@example.com", 350, true));
        walkInWaitlist.enqueue(new Customer(203, "Ethan Hunt", "555-0203", "ethan@example.com", 50, false));

        actionUndoHistory.push("System Initialized with 7 active reservations and 3 waitlist entries.");
    }

    // =========================================================================
    // PHASE 1: LINEAR OPERATIONS
    // =========================================================================
    public synchronized Reservation addReservation(Reservation r) {
        if (r.getReservationId() <= 0) {
            r.setReservationId(nextReservationId++);
        }
        // 1. Add to Doubly Linked List
        activeReservationsList.insertLast(r);

        // 2. Add to BST index
        reservationBST.insert(r);

        // 3. Push to Undo Stack
        actionUndoHistory.push("Added Reservation #" + r.getReservationId() + " for " + r.getCustomerName());

        return r;
    }

    public synchronized boolean cancelReservation(int reservationId) {
        Reservation found = reservationBST.search(reservationId);
        if (found != null) {
            found.setStatus("CANCELLED");
            activeReservationsList.deleteIf(r -> r.getReservationId() == reservationId);
            reservationBST.delete(reservationId);
            actionUndoHistory.push("Cancelled Reservation #" + reservationId + " (" + found.getCustomerName() + ")");
            return true;
        }
        return false;
    }

    public synchronized void enqueueWaitlist(Customer customer) {
        walkInWaitlist.enqueue(customer);
        actionUndoHistory.push("Enqueued Walk-in Customer: " + customer.getName());
    }

    public synchronized Customer dequeueWaitlist() {
        Customer c = walkInWaitlist.dequeue();
        if (c != null) {
            actionUndoHistory.push("Seated Walk-in Customer: " + c.getName());
        }
        return c;
    }

    public ExpressionEvaluator.EvaluationResult calculateBillWithPromo(double subtotal, double discountPct, double taxPct, double serviceFee) {
        String formula = "(subtotal * (1 - (discount / 100))) * (1 + (tax / 100)) + service_fee";
        Map<String, Double> vars = new HashMap<>();
        vars.put("subtotal", subtotal);
        vars.put("discount", discountPct);
        vars.put("tax", taxPct);
        vars.put("service_fee", serviceFee);
        return ExpressionEvaluator.evaluateBillFormula(formula, vars);
    }

    // =========================================================================
    // PHASE 2: HIERARCHICAL & GRAPH OPERATIONS
    // =========================================================================
    public MenuBinaryTree getMenuTree() { return menuTree; }
    public ReservationBST getReservationBST() { return reservationBST; }
    public RestaurantGraph getFloorGraph() { return floorGraph; }

    // =========================================================================
    // PHASE 3: SEARCHING & SORTING
    // =========================================================================
    public SearchEngine.SearchResult<Reservation> searchByPhone(String phone) {
        return SearchEngine.linearSearchByPhone(activeReservationsList.traverseForward(), phone);
    }

    public SearchEngine.SearchResult<Reservation> searchByIdBinary(int id) {
        List<Reservation> list = reservationBST.inorderTraversal();
        Reservation[] arr = list.toArray(new Reservation[0]);
        return SearchEngine.binarySearchById(arr, id);
    }

    public SortingEngine.SortMetrics executeSort(String algorithm, String sortBy, List<SortingEngine.SortStep> steps) {
        List<Reservation> list = activeReservationsList.traverseForward();
        Reservation[] arr = list.toArray(new Reservation[0]);

        Comparator<Reservation> comp;
        switch (sortBy.toLowerCase()) {
            case "time": comp = SortingEngine.BY_TIME; break;
            case "partysize": comp = SortingEngine.BY_PARTY_SIZE; break;
            case "bill": comp = SortingEngine.BY_BILL; break;
            default: comp = SortingEngine.BY_ID; break;
        }

        switch (algorithm.toLowerCase()) {
            case "quick": return SortingEngine.quickSort(arr, comp, steps);
            case "merge": return SortingEngine.mergeSort(arr, comp, steps);
            case "insertion": return SortingEngine.insertionSort(arr, comp, steps);
            default: return SortingEngine.quickSort(arr, comp, steps);
        }
    }

    // =========================================================================
    // PHASE 4: ALGORITHMIC PROBLEM SOLVING
    // =========================================================================
    public GreedyTableScheduler.ScheduleResult runGreedyScheduling() {
        return GreedyTableScheduler.scheduleOptimalSlots(activeReservationsList.traverseForward());
    }

    public DPMealOptimizer.KnapsackResult runDPKnapsack(int budget) {
        return DPMealOptimizer.optimizeMealCombo(menuItemsList, budget);
    }

    public BacktrackingSeating.SeatingAssignmentResult runBacktrackingSeating() {
        return BacktrackingSeating.solveSeating(activeReservationsList.traverseForward(), tableNodesList, floorGraph.getAdjacencyMatrix());
    }

    // Getters for frontend state
    public List<Reservation> getActiveReservations() {
        return activeReservationsList.traverseForward();
    }

    public List<Customer> getWaitlist() {
        return walkInWaitlist.toList();
    }

    public List<String> getUndoHistory() {
        return actionUndoHistory.toList();
    }

    public List<MenuItem> getMenuItems() {
        return menuItemsList;
    }

    public List<TableNode> getTableNodes() {
        return tableNodesList;
    }
}
