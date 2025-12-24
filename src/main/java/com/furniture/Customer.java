package com.furniture;
import java.util.ArrayList;

public class Customer extends User {
    
    // Attributes
    private ShoppingCart myShoppingCart; // Composition 
    private ArrayList<Order> myOrders;   // Aggregation
    private String userAddress;
    private String phoneNumber;

    // Default Constructor 
    public Customer() {
        this.myShoppingCart = new ShoppingCart();
        this.myOrders = new ArrayList<>();
    }

    // Parameterized Constructor
    public Customer(String username, String userId, String userEmail, String userPassword, String userAddress, String phoneNumber) {
        super(username, userId, userEmail, userPassword); // Call Parent
        this.userAddress = userAddress;
        this.phoneNumber = phoneNumber;
        
        this.myShoppingCart = new ShoppingCart(); 
        this.myOrders = new ArrayList<>(); // Initialize the LIST, not a single Order
    }

    public void addToCart(Furniture f) {
        myShoppingCart.additem(f);
    }

    public void removeFromCart(Furniture f) {
        myShoppingCart.removeitem(f);
    }
    public ShoppingCart getShoppingCart(){
        return this.myShoppingCart;
    }

    // Checkout Logic
    public void checkout(PaymentInterface myPayment) {
        // 1. Get Total
        double billAmount = myShoppingCart.calculateTotal();
        
        // 2. Try to Pay
        boolean isPaid = myPayment.pay(billAmount);

        if (isPaid) {
            // 3. Create Order (Pass a COPY of the items)
            Order newOrder = new Order(new ArrayList<>(myShoppingCart.getitem()), billAmount);
            
            // 4. Add to History
            this.myOrders.add(newOrder);
            
            // 5. Clear Cart
            myShoppingCart.clearitem();
            newOrder.printReceipt(); 
        } else {
            System.out.println("Transaction Failed. Please check your balance.");
        }
    }
}