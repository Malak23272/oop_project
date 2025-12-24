package com.furniture;
public interface PaymentInterface {
    boolean isSucceeded();
    boolean pay(double totalAmount);
}

class CashPayment implements PaymentInterface {
    private boolean succeeded;

    public CashPayment() {
        this.succeeded = false;
    }

    @Override 
    public boolean isSucceeded(){
        return succeeded;
    }

    @Override
    public boolean pay(double totalAmount) {
        this.succeeded = true;
        System.out.println("Total amount of cash payment is $" + totalAmount);
        return true;
    }
}

class OnlinePayment implements PaymentInterface {
    private boolean succeeded;
    private String cardHolderName;
    private String cardNumber;
    private String cvv;
    private String expiryDate;

    public OnlinePayment(String cardHolderName,String cardNumber,String cvv, String expiryDate) {
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.expiryDate = expiryDate;
        this.succeeded = false;
    }

    @Override 
    public boolean isSucceeded() {
       return succeeded;
    }

    @Override
    public boolean pay(double totalAmount) {
        if(!validateCard()) {
            return false;
        }
        this.succeeded = true;
        System.out.println("Online payment of $" + totalAmount + " is done successfully");
        return true;
    }

    private boolean validateCard() {
        // Validate card number
        if (cardNumber == null || cardNumber.replace(" ", "").length() != 16) {
            System.out.println("Invalid card number");
            return false;
        }
        
        // Validate CVV
        if (cvv == null || cvv.length() != 3) {
            System.out.println("Invalid CVV");
            return false;
        }
        
        // Validate expiry date
        if (expiryDate == null || expiryDate.isEmpty()) {
            System.out.println("Invalid expiry date");
            return false;
        }
        
        // Validate expiry date format (MM/YY)
        if (!expiryDate.matches("\\d{2}/\\d{2}")) {
            System.out.println("Invalid expiry date format (must be MM/YY)");
            return false;
        }
        
        return true;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }
}
