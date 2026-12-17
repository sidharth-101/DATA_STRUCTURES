package com.restaurant.dsa.models;

import java.io.Serializable;

/**
 * Represents a customer profile with loyalty points and preferences.
 */
public class Customer implements Serializable {
    private int customerId;
    private String name;
    private String phone;
    private String email;
    private int loyaltyPoints;
    private boolean isVip;

    public Customer(int customerId, String name, String phone, String email, int loyaltyPoints, boolean isVip) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.loyaltyPoints = loyaltyPoints;
        this.isVip = isVip;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public int getLoyaltyPoints() { return loyaltyPoints; }
    public boolean isVip() { return isVip; }

    public void addLoyaltyPoints(int points) { this.loyaltyPoints += points; }

    @Override
    public String toString() {
        return String.format("Customer[ID=%d, Name=%s, Phone=%s, Points=%d, VIP=%b]", 
                customerId, name, phone, loyaltyPoints, isVip);
    }
}
