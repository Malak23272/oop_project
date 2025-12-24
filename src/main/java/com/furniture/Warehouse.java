package com.furniture;
import java.util.ArrayList;

public class Warehouse {
    private ArrayList<Furniture> inventory;
    public Warehouse() {
        this.inventory = new ArrayList<>();
    }

    public void additem(Furniture item) {
        inventory.add(item);
        System.out.println(item.getname() + " is added to warehouse");
    } 

    public void removeitem(Furniture item) {
        inventory.remove(item);
        System.out.println("Item is removed successfully");
    } 

    public Furniture findItemByBarcode(String barcode) {
        for (Furniture item : inventory) {
            if (item.getBarcode().equals(barcode)) {
                return item;
            }
        }
        return null; // Moved outside the loop
    }

    public int countItems() {
        return inventory.size();
    } 
    
    public ArrayList<Furniture> listAll() {
        return new ArrayList<>(inventory);
    }
    
    public boolean checkAvailability(String barcode) {
        return findItemByBarcode(barcode) != null;
    }
}