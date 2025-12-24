package com.furniture;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FurnitureTest {

    @Test
    void testFurnitureBasicProperties() {
        // Create a concrete instance (Using 'Wardrobe' or 'Chair' to test the parent class logic)
        // Or if Furniture is not abstract: new Furniture(...)
        
        // Assuming Constructor: ID, Name, Price, Color, Material, Weight, W, D, H, isSale
        Furniture item = new Chair("F001", "Basic Item", 100.0, "Brown", "Wood", 
                                   10.0, 50, 50, 50, false, "Living", false);

        assertEquals("Basic Item", item.getname());
        assertEquals(100.0, item.getprice());
        assertEquals("Wood", item.getmaterial());
    }

    @Test
    void testApplyDiscount() {
        // Test if the base class handles discounts correctly
        Furniture item = new Chair("F002", "Sale Item", 200.0, "White", "Plastic", 
                                   5.0, 50, 50, 50, false, "Kitchen", true); // True = On Sale

        // Apply 50% discount
        double newPrice = item.apply_discount(50);

        assertEquals(100.0, newPrice, "Price should drop from 200 to 100");
        assertEquals(100.0, item.getprice(), "Getter should return the updated price");
    }

    @Test
    void testInvalidDiscount() {
        // Ensure price doesn't go negative
        Furniture item = new Chair("F003", "Test", 100.0, "Red", "Metal", 
                                   5, 50, 50, 50, false, "Kitchen", true);
        
        // Try to discount 110% (Should not be allowed or should cap at 0)
        double newPrice = item.apply_discount(110); 
        
        // Assuming your logic prevents negative prices, check for 0 or expected behavior
        assertTrue(newPrice >= 0, "Price should never be negative");
    }
}