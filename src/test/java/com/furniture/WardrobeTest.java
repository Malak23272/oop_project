package com.furniture;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class WardrobeTest {

    @Test
    void testWardrobeCreation() {
        // Assuming Wardrobe constructor adds specific fields like 'NumDoors' or 'HasMirror'
        // Example: ID, Name, Price, Color, Material, Weight, W, D, H, OnSale, Section, OnSale, NumDoors, HasMirror
        Wardrobe wardrobe = new Wardrobe("W001", "Giant Wardrobe", 500.0, "White", "Oak", 
                                         50.0, 200, 60, 220,  "Bedroom", false,  true);

        // Check Inherited methods
        assertEquals("Giant Wardrobe", wardrobe.getname());
        assertEquals(500.0, wardrobe.getprice());

        // Check Wardrobe-specific methods (Update these to match your actual getters!)
        assertEquals(2, wardrobe.getNumberOfDoors()); 
        assertTrue(wardrobe.hasMirror());
    }

    @Test
    void testWardrobeShippingCalculation() {
        // Wardrobes are heavy. Shipping might be Weight * 5.0 (for example)
        Wardrobe wardrobe = new Wardrobe("W002", "Heavy Wardrobe", 1000.0, "Black", "Steel", 
                                         100.0, 200, 60, 220,  "Bedroom", false, false);

        // If your formula is weight * factor:
        double expectedShipping = 100.0 * 4+30; // Or whatever your Wardrobe shipping logic is
        
        assertEquals(expectedShipping, wardrobe.calculateShippingcost(), 
                     "Shipping should be calculated based on weight");
    }

    @Test
    void testVolumeCalculation() {
        // If you have a method to check if it fits in a room
        Wardrobe wardrobe = new Wardrobe("W003", "Tall Wardrobe", 500.0, "White", "Oak", 
                                         50.0, 100, 50, 250, "Bedroom", false,  false);

        // Width(100) * Depth(50) * Height(250)
        double expectedVolume = 100 * 50 * 250;
        
    }
}