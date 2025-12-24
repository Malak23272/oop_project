package com.furniture;
abstract  class  Furniture implements Comparable <Furniture > , Discountable{
    ///define the attributes 
    protected String Barcode,name,material,color,section;
    protected double price,height,weight,length,width;
     protected boolean is_onsale,is_Assembled;
     protected static int number_ofitems;
//default constructor
public Furniture(){};
//parameterized constructor
public Furniture(String Barcode,String name,String material,String color,String section,double price,double height,
    double weight,double length,double width,boolean is_onsale,boolean is_Assembled){
        this.Barcode=Barcode;
        this.name=name;
        this.material=material;
        this.color=color;
        this.section=section;
        this.price=price;
        this.height=height;
        this.weight=weight;
        this.length=length;
        this.width=width;
        this.is_onsale=is_onsale;
        this.is_Assembled=is_Assembled;
        number_ofitems++;//every time i create furniture item increase the number of items
    }
    //Methods
    public double getprice(){
        return this.price;
    }
    
    public void set_price(double newprice ,User user){
        if(user instanceof Seller){
        this.price=newprice;
        System.err.println("changing price is successful :");}

        else{ System.out.println("Not allowed to change price:");}
        }
     public String getcolor(){
        return this.color;}
     public String getmaterial(){
        return this.material;}
    public double getlength(){
        return this.length;
    }
    public double getwidth(){
        return this.width;
    }
    public double getweight(){
        return this.weight;
    }
    public double getheight(){
        return this.height;
    }
    public String getBarcode(){return this.Barcode;}
    public String getname(){return this.name;}
    public String getsection(){return this.section;}
    public void getDimensions(){
        System.out.println(this.length+this.width+this.height);
    }
    public static int  getNumberofitems(){
        return number_ofitems;
    }
     public void display_info(){
        System.out.println("the Name is:"+this.name+" "+
            "the section is:"+this.section+" "+"the price is:"+this.price+" "+"Barcode is:"+this.Barcode+" "+
            "color is:"+this.color+" "+"it's made of:"+this.material);}
    @Override
    //override the compare to in comparable interface
    public int compareTo(Furniture f) {
    if (this.price == f.getprice()) {
        return 0;
    } else if (this.price > f.getprice()) {
        return 1;
    } else {
        return -1;
    }}
    
    @Override
//override the applydiscount method
public double apply_discount(double percentage){
    if(is_onsale){
        if(percentage > 0 && percentage <= 100){
            double discount_amount = this.price * (percentage / 100);
            this.price -= discount_amount; 
            System.out.println("price after discount:");
            return this.price; 
        }
    } else {
        System.out.println("the item has no discount:");
        return this.price;
    }
    return this.price; // Fallback return
}
      //any item inherit funiture should implement this method
    public abstract  String  get_Assembley_instruction();
    public abstract double calculateShippingcost();
    
    
    @Override
public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    
    Furniture other = (Furniture) obj;//casting the object to furniture
    
    // Compare based on Unique Barcode
    return this.Barcode != null && this.Barcode.equals(other.Barcode);
}
}





    

