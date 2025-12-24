package com.furniture;

public class Table extends Furniture {
           
    private int seatingCapacity;            
    private boolean isExtendable;
    private boolean hasDrawers;
    
    
    //Constructors
        public Table() {
            super();
        }
        public Table(String barcode, String name, double price, String color, String material,
               double weight, double length, double width, double height,String section, boolean isAssembled,boolean isonsale) {
        
         super(barcode, name, material, color, section, price, height, weight, length, width, isonsale, isAssembled);
        
        
        this.isExtendable = false;
        this.hasDrawers = false;
        this.seatingCapacity = 4;
        }
        
        
        //abstract methods
        @Override
    public double calculateShippingcost() {
        double baseCost = weight * 3.0;
        if (isExtendable) {
            baseCost += 20;  
        }
        if (hasDrawers) {
            baseCost += 15;
        }
        return baseCost;
    }
    
    @Override
public String  get_Assembley_instruction() {
    if (!is_Assembled) {
        String instructions = "Table Assembly Instructions:\n" +
               "1. Place tabletop upside down on soft surface (blanket/carpet)\n" +
               "2. Attach legs using provided screws and brackets\n" +
               "3. Tighten all connections firmly with Allen key\n";
        
        if (isExtendable) {
            instructions += "4. Install extension mechanism and rails\n" +
                           "5. Insert extension leaf and test functionality\n";
        }
        
        if (hasDrawers) {
            instructions += "6. Install drawer slides on underside\n" +
                           "7. Insert drawers and test smooth operation\n";
        }
        
        instructions += "8. Flip table upright carefully (get help for heavy tables)\n" +
                       "9. Level the table using adjustable feet\n" +
                       "10. Tighten all screws once more after 24 hours\n" +
                       "Estimated time: 30-45 minutes";
        
        return instructions;
    }
    return "No assembly required - Table arrives fully assembled";
}


//getters & setters

    
    
    public int getSeatingCapacity() { 
        return seatingCapacity; 
    }
    
    public void setSeatingCapacity(int capacity) { 
        if (capacity < 0) {
            throw new IllegalArgumentException("Seating capacity cannot be negative!");
        }
        this.seatingCapacity = capacity; 
    }
    
    public boolean isExtendable() { 
        return isExtendable; 
    }
    
    public void setExtendable(boolean extendable) { 
        this.isExtendable = extendable; 
    }
    
    public boolean hasDrawers() { 
        return hasDrawers; 
    }
    
    public void setHasDrawers(boolean hasDrawers) { 
        this.hasDrawers = hasDrawers; 
    }
    public void display_info() {
         super.display_info();  
               System.out.println("\nSeating Capacity: " + seatingCapacity + " people"  +
               "\nExtendable: " + isExtendable +
               "\nHas Drawers: " + hasDrawers);
    }
} 
