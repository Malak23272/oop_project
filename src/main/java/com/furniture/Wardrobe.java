
package com.furniture;
public class Wardrobe extends Furniture{
    private int numberOfDoors;
    private int numberOfShelves;
    private boolean hasMirror;
    private boolean hasDrawers;
    private int numberOfDrawers;
    
    
    // Constructors
    public Wardrobe() {
        super();
    }
    
    public Wardrobe (String barcode, String name, double price, String color, String material,
               double weight, double length, double width, double height,String section, boolean isAssembled,boolean isonsale) {
        
         super(barcode, name, material, color, section, price, height, weight, length, width, isonsale, isAssembled);
       
        this.numberOfDoors = 2;
        this.numberOfShelves = 3;
        this.hasMirror = true;
        this.hasDrawers = false;
        this.numberOfDrawers = 0;
    }
    
    
    // abstract methods
    @Override
    public double calculateShippingcost() {
        double baseCost = weight * 4.0;  
        
        if (hasMirror) {
            baseCost += 30; 
        }
        
        if (numberOfDoors > 2) {
            baseCost += 15;  
        }
        
        return baseCost;
    }
    
    @Override
    public String get_Assembley_instruction() {
        if (!is_Assembled) {
            String instructions = "Wardrobe Assembly Instructions:\n" +
                   "1. Lay out all parts and hardware on a clean surface\n" +
                   "2. Assemble the base frame first\n" +
                   "3. Attach back panel to the frame\n" +
                   "4. Install side panels and secure with screws\n" +
                   "5. Insert shelves at desired heights\n";
            
            if (hasDrawers) {
                instructions += "6. Install drawer rails and insert drawers\n" +
                               "7. Test drawer sliding mechanism\n";
            }
            
            instructions += "8. Attach door hinges to cabinet body\n" +
                           "9. Hang doors and adjust for proper alignment\n" +
                           "10. Install door handles\n";
            
            if (hasMirror) {
                instructions += "11. Carefully attach mirror to door (handle with care!)\n";
            }
            
            instructions += "12. Stand wardrobe upright with assistance\n" +
                           "13. Secure to wall using provided anti-tip brackets\n" +
                           "14. Final adjustments and tightening\n" +
                           "Estimated time: 60-90 minutes (2 people recommended)";
            
            return instructions;
        }
        return "No assembly required - Wardrobe arrives fully assembled";
    }
    
    
    //getters & setters
public int getNumberOfDoors() {
    return numberOfDoors;
}

public void setNumberOfDoors(int numberOfDoors) {
    if (numberOfDoors <= 0) {
        throw new IllegalArgumentException("Number of doors must be greater than 0");
    }
    if (numberOfDoors > 6) {
        throw new IllegalArgumentException("Number of doors cannot exceed 6");
    }
    this.numberOfDoors = numberOfDoors;
}

public int getNumberOfShelves() {
    return numberOfShelves;
}

public void setNumberOfShelves(int numberOfShelves) {
    if (numberOfShelves < 0) {
        throw new IllegalArgumentException("Number of shelves cannot be negative");
    }
    if (numberOfShelves > 20) {
        throw new IllegalArgumentException("Number of shelves cannot exceed 20");
    }
    this.numberOfShelves = numberOfShelves;
}

public boolean hasMirror() {
    return hasMirror;
}

public void setHasMirror(boolean hasMirror) {
    this.hasMirror = hasMirror;
}

public boolean hasDrawers() {
    return hasDrawers;
}

public void setHasDrawers(boolean hasDrawers) {
    if (!hasDrawers) {
        this.numberOfDrawers = 0;
    }
    this.hasDrawers = hasDrawers;
}

public int getNumberOfDrawers() {
    return numberOfDrawers;
}

public void setNumberOfDrawers(int numberOfDrawers) {
    if (numberOfDrawers < 0) {
        throw new IllegalArgumentException("Number of drawers cannot be negative");
    }
    if (numberOfDrawers > 10) {
        throw new IllegalArgumentException("Number of drawers cannot exceed 10");
    }

    if (numberOfDrawers > 0) {
        this.hasDrawers = true;
    } else {
        this.hasDrawers = false;
    }
    this.numberOfDrawers = numberOfDrawers;
}

    public void display_info() {
         super.display_info();  
               System.out.println("\nNumber of Doors: " + numberOfDoors +
               "\nNumber of Shelves: " + numberOfShelves +
               "\nHas Mirror: " + hasMirror +
               "\nHas Drawers: " + hasDrawers +
               "\nNumber of Drawers: " + numberOfDrawers);
    }
    
}