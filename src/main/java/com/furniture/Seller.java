package com.furniture;
import java.util.ArrayList;

public class Seller extends User {
    private ArrayList<Furniture>items=new ArrayList<Furniture>();
    public Seller(){}
    public Seller(String Username,String UserId,String UserEmail,String UserPassword){
        super(Username,UserId,UserEmail,UserPassword);//call the parent class
    }
    public void updateprice(Furniture f,double price){
        if(items.contains(f)){
            f.set_price(price,this);//by pass the  new price and make sure it's by the seller not anyone else
        }
        else{
            System.out.println("Not available in the list");
        }}
    public void launchproduct(Furniture f,Warehouse globalwarehouse){
        items.add(f);
        globalwarehouse.additem(f);
    }
    public void removeproduct(Furniture f,Warehouse globalwarehouse){
        if(items.contains(f)){
            items.remove(f);
            globalwarehouse.removeitem(f);
        }
        else{System.out.println("The item doesn't exist to be deleted:");}
    }
}
