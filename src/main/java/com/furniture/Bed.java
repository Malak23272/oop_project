package com.furniture;
public class Bed extends Furniture {
    private String mattressType;
    private boolean hasStorage;
    private String size;

    public Bed() {
        super();
    }

    public Bed(String barcode, String name, double price, String color, String material,
               double weight, double length, double width, double height,String section, boolean isAssembled,boolean isonsale) {
        
         super(barcode, name, material, color, section, price, height, weight, length, width, isonsale, isAssembled);
        this.mattressType = "Standard";
        this.hasStorage = false;
        this.size = "Queen";
    }

    @Override
    public double calculateShippingcost() {
        return weight * 2.5; 
    }

    @Override
    public String  get_Assembley_instruction() {
        if (!is_Assembled) {
            return "Bed Assembly Instructions:\n" +
                   "1. Lay out all parts and hardware\n" +
                   "2. Assemble the headboard frame\n" +
                   "3. Attach side rails to headboard\n" +
                   "4. Install center support beam\n" +
                   "5. Attach footboard to side rails\n" +
                   "6. Install slats or box spring support\n" +
                   "7. Add storage drawers if included\n" +
                   "8. Place mattress and test stability\n" +
                   "Estimated time: 45-60 minutes";
        }
        return "No assembly required - Bed arrives fully assembled";
    }

    public String getMattressType() {
        return mattressType;
    }
    
    public void setMattressType(String type) {
        this.mattressType = type;
    }
    
    public boolean hasStorage() {
        return hasStorage;
    }
    
    public void setStorage(boolean value) {
        this.hasStorage = value;
    }
    
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void changeMattressType(String type) {
        this.mattressType = type;
        System.out.println("Mattress type changed to: " + type);
    }
    
    public void checkStorage() {
        if (hasStorage) {
            System.out.println("This bed has storage.");
        } else {
            System.out.println("This bed does not have storage.");
        }
    }

    public void display_info() {
    super.display_info(); 
               System.out.println("\nMattress Type: " + mattressType +
               "\nHas Storage: " + hasStorage +
               "\nSize: " + size);
    }
}




