package com.restaurant.dsa.models;

import java.io.Serializable;

/**
 * Represents a single customer reservation record in the system.
 * Designed for Course 26MCC1L211: Data Structures and Algorithms Practical.
 */
public class Reservation implements Serializable, Comparable<Reservation> {
    private int reservationId;
    private String customerName;
    private String phone;
    private int partySize;
    private String timeSlot;      // Format: "HH:mm" (e.g., "18:30")
    private int timeInMinutes;     // Minutes from midnight for fast comparison (e.g., 18*60 + 30 = 1110)
    private int durationMinutes;   // Duration in minutes (e.g. 60 or 90)
    private int tableId;
    private double billAmount;
    private String status;         // "CONFIRMED", "WAITING", "SEATED", "COMPLETED", "CANCELLED"
    private boolean isVip;

    public Reservation(int reservationId, String customerName, String phone, int partySize, 
                       String timeSlot, int durationMinutes, int tableId, double billAmount, boolean isVip) {
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.phone = phone;
        this.partySize = partySize;
        this.timeSlot = timeSlot;
        this.durationMinutes = durationMinutes;
        this.timeInMinutes = parseTimeToMinutes(timeSlot);
        this.tableId = tableId;
        this.billAmount = billAmount;
        this.status = "CONFIRMED";
        this.isVip = isVip;
    }

    private int parseTimeToMinutes(String time) {
        try {
            String[] parts = time.split(":");
            return Integer.parseInt(parts[0].trim()) * 60 + Integer.parseInt(parts[1].trim());
        } catch (Exception e) {
            return 0;
        }
    }

    // Getters and Setters
    public int getReservationId() { return reservationId; }
    public void setReservationId(int id) { this.reservationId = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String name) { this.customerName = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getPartySize() { return partySize; }
    public void setPartySize(int size) { this.partySize = size; }

    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { 
        this.timeSlot = timeSlot; 
        this.timeInMinutes = parseTimeToMinutes(timeSlot);
    }

    public int getTimeInMinutes() { return timeInMinutes; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int duration) { this.durationMinutes = duration; }

    public int getEndTimeInMinutes() { return timeInMinutes + durationMinutes; }

    public int getTableId() { return tableId; }
    public void setTableId(int tableId) { this.tableId = tableId; }

    public double getBillAmount() { return billAmount; }
    public void setBillAmount(double billAmount) { this.billAmount = billAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isVip() { return isVip; }
    public void setVip(boolean vip) { isVip = vip; }

    @Override
    public int compareTo(Reservation other) {
        return Integer.compare(this.reservationId, other.reservationId);
    }

    @Override
    public String toString() {
        return String.format("[ID: #%03d | %-14s | Tel: %-10s | Guests: %d | Time: %s (%dm) | Table: T%02d | $%.2f | %s%s]",
                reservationId, customerName, phone, partySize, timeSlot, durationMinutes, tableId, billAmount, status, isVip ? " [VIP]" : "");
    }

    public String toJson() {
        return String.format("{\"id\":%d,\"name\":\"%s\",\"phone\":\"%s\",\"partySize\":%d,\"timeSlot\":\"%s\",\"timeInMinutes\":%d,\"duration\":%d,\"tableId\":%d,\"billAmount\":%.2f,\"status\":\"%s\",\"isVip\":%b}",
                reservationId, customerName.replace("\"", "\\\""), phone, partySize, timeSlot, timeInMinutes, durationMinutes, tableId, billAmount, status, isVip);
    }
}
