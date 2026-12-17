package com.restaurant.dsa.models;

import java.io.Serializable;

/**
 * Represents a table/location vertex on the restaurant floor plan graph.
 */
public class TableNode implements Serializable {
    private int tableId;
    private String tableName;   // e.g., "Entrance", "Table 1", "VIP Booth 2", "Patio 3", "Kitchen"
    private String zone;        // "MAIN_DINING", "VIP_LOUNGE", "PATIO", "BAR", "SERVICE"
    private int capacity;       // Seating capacity (e.g. 2, 4, 6, 8)
    private boolean isOccupied;
    private boolean isWindowSeat;
    private int x;              // 2D Layout coordinate X
    private int y;              // 2D Layout coordinate Y

    public TableNode(int tableId, String tableName, String zone, int capacity, boolean isWindowSeat, int x, int y) {
        this.tableId = tableId;
        this.tableName = tableName;
        this.zone = zone;
        this.capacity = capacity;
        this.isOccupied = false;
        this.isWindowSeat = isWindowSeat;
        this.x = x;
        this.y = y;
    }

    public int getTableId() { return tableId; }
    public String getTableName() { return tableName; }
    public String getZone() { return zone; }
    public int getCapacity() { return capacity; }
    public boolean isOccupied() { return isOccupied; }
    public void setOccupied(boolean occupied) { isOccupied = occupied; }
    public boolean isWindowSeat() { return isWindowSeat; }
    public int getX() { return x; }
    public int getY() { return y; }

    @Override
    public String toString() {
        return String.format("[T%02d: %s (%s, Cap: %d, Window: %b, Occupied: %b)]",
                tableId, tableName, zone, capacity, isWindowSeat, isOccupied);
    }

    public String toJson() {
        return String.format("{\"id\":%d,\"name\":\"%s\",\"zone\":\"%s\",\"capacity\":%d,\"isOccupied\":%b,\"isWindow\":%b,\"x\":%d,\"y\":%d}",
                tableId, tableName, zone, capacity, isOccupied, isWindowSeat, x, y);
    }
}
