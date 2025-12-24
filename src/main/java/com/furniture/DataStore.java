package com.furniture;

import java.util.ArrayList;

public class DataStore {
    private static DataStore instance;
    private Warehouse warehouse;
    private ArrayList<User> users;

    private DataStore() {
        warehouse = new Warehouse();
        users = new ArrayList<>();
        initData();
    }

    public static DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    public Warehouse getWarehouse() { return warehouse; }
    public ArrayList<User> getUsers() { return users; }

    private void initData() {
        // 1. Create Users
        users.add(new Seller("bob", "S01", "bob@store.com", "123"));
        users.add(new Customer("alice", "C01", "alice@gmail.com", "123", "Cairo", "010"));

        // 2. STOCK THE WAREHOUSE
        // We add real objects instead of Strings.
        
        // --- CHAIRS ---
        warehouse.additem(new Chair("C01", "Office Chair", 50.0, "Black", "Mesh", 10.0, 50, 50, 100, false, "Chair", false));
        warehouse.additem(new Chair("C02", "Dining Chair", 75.0, "Brown", "Wood", 5.0, 40, 40, 90, false, "Chair", false));
        warehouse.additem(new Chair("C03", "Rocking Chair", 120.0, "White", "Wood", 15.0, 60, 80, 100, false, "Chair", false));

        // --- TABLES ---
        // (Adjust constructor arguments to match your Table.java)
        warehouse.additem(new Table("T01", "Coffee Table", 200.0, "Brown", "Glass", 20.0, 100, 60, 45, "living section", false, true));
        warehouse.additem(new Table("T02", "Dining Table", 350.0, "White", "Oak", 40.0, 180, 90, 75, "Dining section", true, false));

        // --- SOFAS ---
        warehouse.additem(new Sofa("S01", "2-Seater Sofa", 500.0, "Grey", "Fabric", 50.0, 160, 80, 90, "living room", false,true));
        warehouse.additem(new Sofa("S02", "Corner Sofa", 800.0, "Blue", "Velvet", 80.0, 250, 200, 90, "living room", false, true));

        // --- BEDS ---
        warehouse.additem(new Bed("B01", "Single Bed", 300.0, "Wood", "Pine", 40.0, 100, 200, 50, "bed room", false, false));
        warehouse.additem(new Bed("B02", "King Bed", 600.0, "White", "Leather", 70.0, 180, 200, 60, "bed room", false, true));

        // --- WARDROBES ---
        warehouse.additem(new Wardrobe("W01", "Small Wardrobe", 400.0, "White", "Wood", 60.0, 100, 50, 200, "bed room", false, true)); 
        warehouse.additem(new Wardrobe("W02", "Large Wardrobe", 650.0, "Black", "Wood", 90.0, 200, 60, 220, "bed room", false,  true));

        // --- TV UNITS ---
        warehouse.additem(new TvUnit("TV01", "TV Stand","Metal","Black", "living room", 150.0, 15.0, 120, 40, 50, true,true,3,110,true));
        warehouse.additem(new TvUnit("TV02", "Wall Unit", "Wood", "Brown", "living room",200, 30.0, 200, 40, 70, true,false,3,110,true));
    }
}

