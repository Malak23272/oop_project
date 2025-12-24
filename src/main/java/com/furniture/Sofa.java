
package com.furniture;
public class Sofa extends Furniture {
    private int numberOfSeats;
    private boolean hasRecliner;
    private boolean hasRemovableCushions;
    
    // Constructors
    public Sofa() {
        super();
    }
    public Sofa (String barcode, String name, double price, String color, String material,
               double weight, double length, double width, double height,String section, boolean isAssembled,boolean isonsale) {
        
         super(barcode, name, material, color, section, price, height, weight, length, width, isonsale, isAssembled);
       
        this.numberOfSeats = 3;
        this.hasRecliner = false;
        this.hasRemovableCushions = true;
    }
    
    
    // abstract methods
    @Override
    public double calculateShippingcost() {
        double baseCost = weight * 3.5; 
        
        if (hasRecliner) {
            baseCost += 40;  
        }
        
        if (numberOfSeats > 3) {
            baseCost += 25;
        }
        return baseCost;
    }
    
        @Override
    public String get_Assembley_instruction() {
        if (!is_Assembled) {
            String instructions = "Sofa Assembly Instructions:\n" +
                   "1. Unpack all parts carefully and check inventory\n" +
                   "2. Remove all protective packaging\n" +
                   "3. Attach legs/feet to the base using provided screws\n" +
                   "4. Connect sofa sections if applicable (align brackets)\n";
            
            if (hasRecliner) {
                instructions += "5. Connect recliner mechanism to seat frame\n" +
                               "6. Test reclining function (DO NOT force)\n";
            }
            
            instructions += "7. Place backrest cushions in position\n" +
                           "8. Arrange seat cushions evenly\n";
            
            if (hasRemovableCushions) {
                instructions += "9. Ensure cushion covers are properly zipped\n";
            }
            
            instructions += "10. Position sofa in desired location\n" +
                           "11. Allow 24 hours for cushions to fully expand\n" +
                           "Estimated time: 30-60 minutes (2 people recommended for large sofas)";
            
            return instructions;
        }
        return "No assembly required - Sofa arrives fully assembled";
    }
    
    //getters and setters
    public int getNumberOfSeats() {
        return numberOfSeats;
    }
    
    public void setNumberOfSeats(int numberOfSeats) {
        if (numberOfSeats <= 0) {
            throw new IllegalArgumentException("Number of seats must be greater than 0");
        }
        if (numberOfSeats > 10) {
            throw new IllegalArgumentException("Number of seats cannot exceed 10");
        }
        this.numberOfSeats = numberOfSeats;
    }
    
    public boolean hasRecliner() {
        return hasRecliner;
    }
    
    public void setHasRecliner(boolean hasRecliner) {
        this.hasRecliner = hasRecliner;
    }
    
    public boolean hasRemovableCushions() {
        return hasRemovableCushions;
    }
    
    public void setHasRemovableCushions(boolean hasRemovableCushions) {
        this.hasRemovableCushions = hasRemovableCushions;
    }
    
    public void display_info(){
         super.display_info(); 
              System.out.println( "\nNumber of Seats: " + numberOfSeats +
               "\nHas Recliner: " + hasRecliner +
               "\nHas Removable Cushions: " + hasRemovableCushions);
    }
    
}