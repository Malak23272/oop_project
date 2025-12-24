package com.furniture;
import java.util.ArrayList;

import java.util.Collections;

public class ShoppingCart {
    private ArrayList<Furniture> items;

    //Default constructor
    public ShoppingCart(){
        this.items = new ArrayList<>();
    }

    //Constructor with initial furniture items
    public ShoppingCart(ArrayList<Furniture> items) {
        this.items = new ArrayList<>(items); // Defensive copy
    }

    public void additem(Furniture item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add null item to cart");
        }
        items.add(item);
        System.out.println(item.getname() + " added to cart successfully.");
    }

    public void removeitem(Furniture item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot remove null item from cart");
        }
        
        if (!items.remove(item)) {
            throw new IllegalArgumentException("Item not found in cart: " + item.getname());
        }
        System.out.println(item.getname() + " removed from cart successfully.");
    }

    public double calculateTotal() {
        double total = 0.0;
        for (Furniture item : items) {
            total += item.getprice();
        }
        return total;
    }

    public void clearitem() {
        items.clear();
        System.out.println("Shopping cart cleared.");
    }
    
    public int getItemCount() {
        return items.size();
    }
    public ArrayList<Furniture> getitem(){
        return items;
    }
    
    public boolean isEmpty() {
        return items.isEmpty();
    }
    
    public void sortItems() {
        Collections.sort(items);
        System.out.println("Cart items sorted successfully.");
    }
    
    public boolean contains(Furniture item) {
        return items.contains(item);
    }

    public void displayCart() {
        if (isEmpty()) {
            System.out.println("Shopping cart is empty.");
            return;
        }

        System.out.println(String.format("%-5s %-20s %-15s %-10s", "No.", "Name", "Type", "Price"));
        
        for (int i = 0; i < items.size(); i++) {
            Furniture item = items.get(i);
            System.out.println(String.format("%-5d %-20s %-15s $%-10.2f", 
                (i + 1), 
                item.getname(), 
                item.getClass().getSimpleName(), 
                item.getprice()));
        }
        
        System.out.println(String.format("Total Items: %d | Total Price: $%.2f", getItemCount(), calculateTotal()));
    }

    @Override
    public String toString() {
        return String.format("ShoppingCart[Items=%d, Total=$%.2f]", 
            getItemCount(), calculateTotal());
    }
}