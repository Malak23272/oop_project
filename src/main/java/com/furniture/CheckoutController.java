package com.furniture;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.VBox;

public class CheckoutController {

    @FXML private ListView<String> orderItemsList;
    @FXML private Label subtotalLabel;
    @FXML private Label taxLabel;
    @FXML private Label deliveryLabel;
    @FXML private Label totalLabel;
    
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private TextArea addressArea;
    @FXML private TextField cityField;
    
    @FXML private RadioButton cashRadio;
    @FXML private RadioButton cardRadio;
    @FXML private RadioButton bankRadio;
    @FXML private ToggleGroup paymentGroup;
    
    @FXML private VBox cardDetailsBox;
    @FXML private TextField cardNumberField;
    @FXML private TextField expiryField;
    @FXML private TextField cvvField;
    
    // Order data
    private ObservableList<String> cartItems = FXCollections.observableArrayList();
    private double subtotal = 0.0;
    private double taxRate = 0.14; // 14% tax
    private double deliveryFee = 50.0;
    private double total = 0.0;

    @FXML
    public void initialize() {
        System.out.println("CheckoutController initialized");
        
        // Load sample cart items (you'll pass real data later)
        loadSampleData();
        
        // Calculate and display prices
        calculateTotal();
        
        // Add listener to payment method selection
        if (paymentGroup != null) {
            paymentGroup.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue == cardRadio) {
                    cardDetailsBox.setVisible(true);
                    cardDetailsBox.setManaged(true);
                } else {
                    cardDetailsBox.setVisible(false);
                    cardDetailsBox.setManaged(false);
                }
            });
        }
    }
    
    private void loadSampleData() {
        // Sample cart items - Replace with real data passed from CustomerController
        cartItems.add("Office Chair - $50.00");
        cartItems.add("Coffee Table - $200.00");
        cartItems.add("2-Seater Sofa - $500.00");
        
        orderItemsList.setItems(cartItems);
        
        // Calculate subtotal from items
        subtotal = 0.0;
        for (String item : cartItems) {
            try {
                String priceStr = item.substring(item.indexOf("$") + 1);
                subtotal += Double.parseDouble(priceStr);
            } catch (Exception e) {
                System.err.println("Error parsing price from: " + item);
            }
        }
    }
    
    private void calculateTotal() {
        double tax = subtotal * taxRate;
        total = subtotal + tax + deliveryFee;
        
        // Update labels
        subtotalLabel.setText(String.format("$%.2f", subtotal));
        taxLabel.setText(String.format("$%.2f", tax));
        deliveryLabel.setText(String.format("$%.2f", deliveryFee));
        totalLabel.setText(String.format("$%.2f", total));
    }
    
    @FXML
    private void handleBack(ActionEvent event) {
        // Go back to main customer screen
        Stage stage = (Stage) nameField.getScene().getWindow();
        stage.close();
        System.out.println("Going back to shopping...");
    }
    
    @FXML
    private void handleCancel(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Cancel Order");
        alert.setHeaderText("Are you sure you want to cancel this order?");
        alert.setContentText("All items in your cart will be removed.");
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                Stage stage = (Stage) nameField.getScene().getWindow();
                stage.close();
                System.out.println("Order cancelled");
            }
        });
    }
    
    @FXML
    private void handlePlaceOrder(ActionEvent event) {
        // Validate customer information
        if (!validateFields()) {
            return;
        }
        
        // Get selected payment method
        String paymentMethod = "";
        if (cashRadio.isSelected()) {
            paymentMethod = "Cash on Delivery";
        } else if (cardRadio.isSelected()) {
            paymentMethod = "Credit/Debit Card";
            if (!validateCardDetails()) {
                return;
            }
        } else if (bankRadio.isSelected()) {
            paymentMethod = "Bank Transfer";
        } else {
            showAlert("Payment Method Required", "Please select a payment method");
            return;
        }
        
        // Show success message
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Order Placed Successfully!");
        alert.setHeaderText("Thank you for your order!");
        alert.setContentText(
            "Order Details:\n" +
            "Name: " + nameField.getText() + "\n" +
            "Total: $" + String.format("%.2f", total) + "\n" +
            "Payment Method: " + paymentMethod + "\n\n" +
            "Your order will be delivered to:\n" +
            addressArea.getText() + ", " + cityField.getText() + "\n\n" +
            "Delivery time: 3-5 business days"
        );
        
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                // Close checkout window and return to main screen
                Stage stage = (Stage) nameField.getScene().getWindow();
                stage.close();
                System.out.println("Order placed successfully!");
            }
        });
    }
    
    private boolean validateFields() {
        StringBuilder errors = new StringBuilder();
        
        if (nameField.getText().trim().isEmpty()) {
            errors.append("- Please enter your name\n");
        }
        
        if (emailField.getText().trim().isEmpty()) {
            errors.append("- Please enter your email\n");
        } else if (!emailField.getText().contains("@")) {
            errors.append("- Please enter a valid email address\n");
        }
        
        if (phoneField.getText().trim().isEmpty()) {
            errors.append("- Please enter your phone number\n");
        }
        
        if (addressArea.getText().trim().isEmpty()) {
            errors.append("- Please enter your delivery address\n");
        }
        
        if (cityField.getText().trim().isEmpty()) {
            errors.append("- Please enter your city\n");
        }
        
        if (errors.length() > 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Validation Error");
            alert.setHeaderText("Please fill in all required fields:");
            alert.setContentText(errors.toString());
            alert.showAndWait();
            return false;
        }
        
        return true;
    }
    
    private boolean validateCardDetails() {
        StringBuilder errors = new StringBuilder();
        
        if (cardNumberField.getText().trim().isEmpty()) {
            errors.append("- Please enter card number\n");
        } else if (cardNumberField.getText().replaceAll("\\s", "").length() != 16) {
            errors.append("- Card number must be 16 digits\n");
        }
        
        if (expiryField.getText().trim().isEmpty()) {
            errors.append("- Please enter expiry date (MM/YY)\n");
        }
        
        if (cvvField.getText().trim().isEmpty()) {
            errors.append("- Please enter CVV\n");
        } else if (cvvField.getText().length() != 3) {
            errors.append("- CVV must be 3 digits\n");
        }
        
        if (errors.length() > 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Card Validation Error");
            alert.setHeaderText("Please check your card details:");
            alert.setContentText(errors.toString());
            alert.showAndWait();
            return false;
        }
        
        return true;
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    // Method to receive cart data from CustomerController
    public void setCartData(ObservableList<String> items, double cartTotal) {
        System.out.println("setCartData called with " + items.size() + " items, total: $" + cartTotal);
        
        this.cartItems.clear();
        this.cartItems.addAll(items);
        this.subtotal = cartTotal;
        
        orderItemsList.setItems(this.cartItems);
        calculateTotal();
        
        System.out.println("Cart data set successfully");
    }
}