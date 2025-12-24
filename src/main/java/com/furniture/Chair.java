package com.furniture;
public class Chair extends Furniture {
    
    private boolean hasArmrests;
    private boolean isAdjustable;
    private int maxWeightCapacity;
    

        //Constructors
        public Chair() {
            super();
        }
       public Chair(String barcode, String name, double price, String color, String material, 
             double weight, double length, double width, double height, 
             boolean isAssembled, String section, boolean isonsale) {
    
    // REORDERED to match Furniture(barcode, name, material, color, section, price...)
    super(barcode, name, material, color, section, price, height, weight, length, width, isonsale, isAssembled);
    
    this.hasArmrests = false;
    this.isAdjustable = false;
    this.maxWeightCapacity = 120;  
}
        
        //abstract methods
        @Override
        public double calculateShippingcost(){
         return weight * 2.5;  
    }
        
       @Override
    public String  get_Assembley_instruction() {
        if (!super.is_Assembled) {
            return "Chair Assembly Instructions:\n" +
                   "1. Attach wheels/legs to base\n" +
                   "2. Install gas lift cylinder (if adjustable)\n" +
                   "3. Attach seat to base\n" +
                   "4. Attach backrest and secure with screws\n" +
                   "5. Adjust height and test stability\n" +
                   "6. Install armrests if included\n" +
                   "Estimated time: 15-20 minutes";
        }
        return "No assembly required - Chair arrives fully assembled";
    }
    
    //getters & setters
    
    public boolean hasArmrests() { 
        return hasArmrests; 
    }
    
    public void setHasArmrests(boolean hasArmrests) { 
        this.hasArmrests = hasArmrests; 
    }
    
    public boolean isAdjustable() { 
        return isAdjustable; 
    }
    
    public void setAdjustable(boolean adjustable) { 
        this.isAdjustable = adjustable; 
    }
    
    public int getMaxWeightCapacity() { 
        return maxWeightCapacity; 
    }
    
    public void setMaxWeightCapacity(int capacity) { 
        this.maxWeightCapacity = capacity; 
    }
    
    @Override
    public void display_info() {
        super.display_info();
        System.out.println( "\nHas Armrests: " + hasArmrests +"\nAdjustable Height: " + 
        isAdjustable +"\nMax Weight Capacity: " + maxWeightCapacity + " kg" );

    }
    
}
