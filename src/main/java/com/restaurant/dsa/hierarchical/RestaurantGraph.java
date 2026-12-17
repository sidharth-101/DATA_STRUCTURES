package com.restaurant.dsa.hierarchical;

import com.restaurant.dsa.linear.CustomQueue;
import com.restaurant.dsa.linear.CustomStack;
import com.restaurant.dsa.models.TableNode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Phase 2: Hierarchical and Graph Structures (CLO2)
 * Represents the Restaurant Floor Plan Graph.
 * Supports:
 * 1. Adjacency Matrix representation
 * 2. Adjacency List representation
 * 3. Breadth-First Search (BFS) for shortest path table allocation
 * 4. Depth-First Search (DFS) for waiter service route & floor patrol
 */
public class RestaurantGraph implements Serializable {

    public static class Edge implements Serializable {
        public int sourceId;
        public int targetId;
        public int weightMeters; // Distance in meters

        public Edge(int sourceId, int targetId, int weightMeters) {
            this.sourceId = sourceId;
            this.targetId = targetId;
            this.weightMeters = weightMeters;
        }
    }

    private final int numVertices;
    private final TableNode[] vertices;
    private final Map<Integer, Integer> tableIdToIndex;
    private final int[][] adjacencyMatrix;
    private final List<List<Edge>> adjacencyList;

    public RestaurantGraph(int numVertices) {
        this.numVertices = numVertices;
        this.vertices = new TableNode[numVertices];
        this.tableIdToIndex = new HashMap<>();
        this.adjacencyMatrix = new int[numVertices][numVertices];
        this.adjacencyList = new ArrayList<>();

        for (int i = 0; i < numVertices; i++) {
            this.adjacencyList.add(new ArrayList<>());
            for (int j = 0; j < numVertices; j++) {
                this.adjacencyMatrix[i][j] = (i == j) ? 0 : -1; // -1 means no direct edge
            }
        }
    }

    public void addVertex(int index, TableNode table) {
        if (index >= 0 && index < numVertices) {
            vertices[index] = table;
            tableIdToIndex.put(table.getTableId(), index);
        }
    }

    public void addEdge(int uIndex, int vIndex, int weightMeters) {
        if (uIndex >= 0 && uIndex < numVertices && vIndex >= 0 && vIndex < numVertices) {
            // Undirected graph (walkways allow two-way movement)
            adjacencyMatrix[uIndex][vIndex] = weightMeters;
            adjacencyMatrix[vIndex][uIndex] = weightMeters;

            adjacencyList.get(uIndex).add(new Edge(vertices[uIndex].getTableId(), vertices[vIndex].getTableId(), weightMeters));
            adjacencyList.get(vIndex).add(new Edge(vertices[vIndex].getTableId(), vertices[uIndex].getTableId(), weightMeters));
        }
    }

    /**
     * Factory method: Creates the standard restaurant floor layout graph.
     */
    public static RestaurantGraph createStandardRestaurantLayout() {
        RestaurantGraph graph = new RestaurantGraph(10);

        // 10 Floor vertices: Table ID, Name, Zone, Capacity, isWindow, X, Y
        graph.addVertex(0, new TableNode(0, "Main Entrance", "ENTRANCE", 0, false, 50, 250));
        graph.addVertex(1, new TableNode(1, "Table 1 (Family)", "MAIN_DINING", 6, false, 200, 150));
        graph.addVertex(2, new TableNode(2, "Table 2 (Booth)", "MAIN_DINING", 4, false, 200, 350));
        graph.addVertex(3, new TableNode(3, "Table 3 (Couples)", "MAIN_DINING", 2, false, 350, 150));
        graph.addVertex(4, new TableNode(4, "VIP Booth 1", "VIP_LOUNGE", 8, true, 350, 350));
        graph.addVertex(5, new TableNode(5, "VIP Booth 2", "VIP_LOUNGE", 6, true, 500, 350));
        graph.addVertex(6, new TableNode(6, "Patio Table 1", "PATIO", 4, true, 500, 150));
        graph.addVertex(7, new TableNode(7, "Patio Table 2", "PATIO", 4, true, 650, 150));
        graph.addVertex(8, new TableNode(8, "Chef's Kitchen", "SERVICE", 0, false, 500, 480));
        graph.addVertex(9, new TableNode(9, "Cocktail Bar", "BAR", 10, false, 650, 350));

        // Connect aisle walkways (with distance weights in meters)
        graph.addEdge(0, 1, 6);  // Entrance -> Table 1
        graph.addEdge(0, 2, 6);  // Entrance -> Table 2
        graph.addEdge(1, 3, 5);  // Table 1 -> Table 3
        graph.addEdge(2, 4, 5);  // Table 2 -> VIP 1
        graph.addEdge(3, 4, 8);  // Table 3 -> VIP 1 (cross aisle)
        graph.addEdge(3, 6, 6);  // Table 3 -> Patio 1
        graph.addEdge(4, 5, 5);  // VIP 1 -> VIP 2
        graph.addEdge(5, 8, 4);  // VIP 2 -> Kitchen
        graph.addEdge(5, 9, 7);  // VIP 2 -> Bar
        graph.addEdge(6, 7, 5);  // Patio 1 -> Patio 2
        graph.addEdge(7, 9, 8);  // Patio 2 -> Bar
        graph.addEdge(8, 9, 6);  // Kitchen -> Bar

        return graph;
    }

    /**
     * Breadth-First Search (BFS) Traversal using CustomQueue.
     * Practical use: Finding the shortest hop path from Entrance (start) to all tables.
     */
    public List<TableNode> bfsTraversal(int startVertexIndex) {
        List<TableNode> traversalOrder = new ArrayList<>();
        if (startVertexIndex < 0 || startVertexIndex >= numVertices) return traversalOrder;

        boolean[] visited = new boolean[numVertices];
        CustomQueue<Integer> queue = new CustomQueue<>();

        visited[startVertexIndex] = true;
        queue.enqueue(startVertexIndex);

        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            traversalOrder.add(vertices[current]);

            // Explore all unvisited neighbors
            for (int neighbor = 0; neighbor < numVertices; neighbor++) {
                if (adjacencyMatrix[current][neighbor] > 0 && !visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.enqueue(neighbor);
                }
            }
        }
        return traversalOrder;
    }

    /**
     * Depth-First Search (DFS) Traversal using CustomStack (Iterative).
     * Practical use: Comprehensive waiter service patrol route.
     */
    public List<TableNode> dfsTraversal(int startVertexIndex) {
        List<TableNode> traversalOrder = new ArrayList<>();
        if (startVertexIndex < 0 || startVertexIndex >= numVertices) return traversalOrder;

        boolean[] visited = new boolean[numVertices];
        CustomStack<Integer> stack = new CustomStack<>();

        stack.push(startVertexIndex);

        while (!stack.isEmpty()) {
            int current = stack.pop();

            if (!visited[current]) {
                visited[current] = true;
                traversalOrder.add(vertices[current]);

                // Push unvisited neighbors in reverse order to process in natural index order
                for (int neighbor = numVertices - 1; neighbor >= 0; neighbor--) {
                    if (adjacencyMatrix[current][neighbor] > 0 && !visited[neighbor]) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        return traversalOrder;
    }

    /**
     * BFS Shortest Path between two tables (e.g. Entrance to Table 7).
     */
    public List<TableNode> findShortestPathBfs(int startId, int targetId) {
        Integer startIdx = tableIdToIndex.get(startId);
        Integer targetIdx = tableIdToIndex.get(targetId);
        if (startIdx == null || targetIdx == null) return new ArrayList<>();

        int[] parent = new int[numVertices];
        boolean[] visited = new boolean[numVertices];
        for (int i = 0; i < numVertices; i++) parent[i] = -1;

        CustomQueue<Integer> queue = new CustomQueue<>();
        visited[startIdx] = true;
        queue.enqueue(startIdx);

        boolean found = false;
        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            if (current == targetIdx) {
                found = true;
                break;
            }

            for (int neighbor = 0; neighbor < numVertices; neighbor++) {
                if (adjacencyMatrix[current][neighbor] > 0 && !visited[neighbor]) {
                    visited[neighbor] = true;
                    parent[neighbor] = current;
                    queue.enqueue(neighbor);
                }
            }
        }

        List<TableNode> path = new ArrayList<>();
        if (found) {
            int curr = targetIdx;
            while (curr != -1) {
                path.add(0, vertices[curr]);
                curr = parent[curr];
            }
        }
        return path;
    }

    public TableNode[] getVertices() { return vertices; }
    public int[][] getAdjacencyMatrix() { return adjacencyMatrix; }
    public List<List<Edge>> getAdjacencyList() { return adjacencyList; }
    public int getNumVertices() { return numVertices; }
}
