package com.furniture;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

public class Order {
    private int orderId;
    private Date date;
    private double finalTotal;
    private String status;
    private ArrayList<Furniture> itemsSnapshot;
    

    public Order(ArrayList<Furniture> cartItems, double total) {
        this.orderId = new Random().nextInt(10000); // Random ID
        this.date = new Date(); // Current time
        this.status = "Paid";
        this.finalTotal = total;
        // Save a copy of the items
        this.itemsSnapshot = new ArrayList<>(cartItems);
    }

    public void printReceipt() {
        System.out.println("=== ORDER #" + orderId + " ===");
        System.out.println("Date: " + date);
        System.out.println("Total Paid: $" + finalTotal);
        System.out.println("Items: " + itemsSnapshot.size());
        System.out.println("your order Status:"+this.status);
        System.out.println("========================");
    }
}