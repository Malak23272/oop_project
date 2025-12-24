package com.furniture;
public class TvUnit extends Furniture {
    private int numberOfDrawers;
    private double maxTVSize;
    private boolean ledLights;

    public TvUnit() {
            super();
        }
    public TvUnit(
            String Barcode,
            String name,
            String material,
            String color,
            String section,
            double price,
            double height,
            double weight,
            double length,
            double width,
            boolean is_onsale,
            boolean is_Assembled,
            int numberOfDrawers,
            double maxTVSize,
            boolean ledLights
    ) {
        super(Barcode, name, material, color, section,
              price, height, weight, length, width,
              is_onsale, is_Assembled);

        this.numberOfDrawers = numberOfDrawers;
        this.maxTVSize = maxTVSize;
        this.ledLights = ledLights;
    }
  //abstract methods
    @Override
    public String get_Assembley_instruction() {
        if (super.is_Assembled)
        return "Attach legs, fix drawers, and secure TV platform.";
    else 
        return "No assembly required - TvUnit arrives fully assembled";
    }

    @Override
    public double calculateShippingcost() {
        return this.weight * 2.5; // simple example logic
    }
    //methods
    public void addDrawer() {
        numberOfDrawers++;
    }

    public void removeDrawer() {
        if (numberOfDrawers > 0)
            numberOfDrawers--;
    }

    public void turnOnLEDLights() {
        ledLights = true;
    }

    public void turnOffLEDLights() {
        ledLights = false;
    }

    public int getNumberOfDrawers() {
        return numberOfDrawers;
    }

    public void setNumberOfDrawers(int value) {
        if (value >= 0)
            this.numberOfDrawers = value;
    }

    public double getMaxTVSize() {
        return maxTVSize;
    }

    public void setMaxTVSize(double size) {
        if (size > 0)
            this.maxTVSize = size;
    }

    public boolean hasLEDLights() {
        return ledLights;
    }

    public void setLEDLights(boolean value) {
        this.ledLights = value;
    }



}