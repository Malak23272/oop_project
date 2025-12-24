package com.furniture;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.fxml.FXMLLoader;
import javafx.event.ActionEvent;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class CustomerControllerController {

    @FXML private Label welcomeLabel;
    @FXML private Label cartItemsLabel;
    @FXML private Label cartTotalLabel;
    @FXML private Button logoutBtn;
    @FXML private FlowPane productsPane;
    @FXML private ListView<String> cartListView;
    @FXML private TextField searchField;
    @FXML private TextField minPriceField;
    @FXML private TextField maxPriceField;

    // Shopping cart data
    private ObservableList<String> cartItems = FXCollections.observableArrayList();
    private double cartTotal = 0.0;
    private int itemCount = 0;

    @FXML
    public void initialize() {
        System.out.println("CustomerControllerController initialized");
        cartListView.setItems(cartItems);
        loadProducts();
        updateCartDisplay();
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        try {
            Stage stage = (Stage) logoutBtn.getScene().getWindow();
            stage.close();
            System.out.println("User logged out");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void showAllItems(ActionEvent event) {
        loadProducts();
    }

    // --- FILTER BUTTONS ---
    @FXML private void filterChairs(ActionEvent event) { filterByCategory("Chair"); }
    @FXML private void filterTables(ActionEvent event) { filterByCategory("Table"); }
    @FXML private void filterSofas(ActionEvent event) { filterByCategory("Sofa"); }
    @FXML private void filterBeds(ActionEvent event) { filterByCategory("Bed"); }
    @FXML private void filterWardrobes(ActionEvent event) { filterByCategory("Wardrobe"); }
    @FXML private void filterTvUnits(ActionEvent event) { filterByCategory("TV Unit"); }

    @FXML
    private void handleSearch(ActionEvent event) {
        String searchText = searchField.getText().toLowerCase();
        if (searchText.isEmpty()) {
            loadProducts();
        } else {
            searchProducts(searchText);
        }
    }

    @FXML
    private void applyPriceFilter(ActionEvent event) {
        try {
            double minPrice = minPriceField.getText().isEmpty() ? 0 : 
                            Double.parseDouble(minPriceField.getText());
            double maxPrice = maxPriceField.getText().isEmpty() ? Double.MAX_VALUE : 
                            Double.parseDouble(maxPriceField.getText());
            
            filterByPrice(minPrice, maxPrice);
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter valid numbers for price range");
        }
    }

    // --- SORTING LOGIC ---
    @FXML
    private void handleSortByPrice(ActionEvent event) {
        System.out.println("Sorting items by price...");
        productsPane.getChildren().clear();

        Warehouse warehouse = DataStore.getInstance().getWarehouse();
        // Create a copy of the list to sort without altering original storage
        ArrayList<Furniture> sortedList = new ArrayList<>(warehouse.listAll());

        // Sort using your Comparable interface
        Collections.sort(sortedList);

        for (Furniture item : sortedList) {
            displayFurnitureItem(item);
        }
    }

    // --- CART LOGIC ---
    @FXML
    private void viewCart(ActionEvent event) {
        showAlert("Shopping Cart", "Cart contains " + itemCount + " items\nTotal: $" + 
                 String.format("%.2f", cartTotal));
    }

    @FXML
    private void checkout(ActionEvent event) {
        if (itemCount == 0) {
            showAlert("Empty Cart", "Your cart is empty!");
            return;
        }
        
        try {
            // Find the FXML file
            String[] paths = {
                "/Checkout.fxml", "/fxml/Checkout.fxml", "/com/furniture/fxml/Checkout.fxml",
                "Checkout.fxml", "/com/furniture/Checkout.fxml"
            };
            
            java.net.URL checkoutURL = null;
            for (String path : paths) {
                checkoutURL = getClass().getResource(path);
                if (checkoutURL != null) break;
            }
            
            if (checkoutURL == null) {
                showAlert("File Not Found", "Could not find Checkout.fxml");
                return;
            }
            
            FXMLLoader loader = new FXMLLoader(checkoutURL);
            Parent root = loader.load();
            
            CheckoutController checkoutController = loader.getController();
            if (checkoutController != null) {
                checkoutController.setCartData(cartItems, cartTotal);
                
                Stage checkoutStage = new Stage();
                checkoutStage.setTitle("Checkout - Furniture Store");
                checkoutStage.setScene(new Scene(root));
                checkoutStage.show();
            } else {
                showAlert("Error", "CheckoutController is null!");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Unexpected error opening checkout: " + e.getMessage());
        }
    }

    // --- BACKEND CONNECTION METHODS ---

    private void loadProducts() {
        loadProducts(null);
    }
    
    private void loadProducts(String categoryFilter) {
        productsPane.getChildren().clear();
        
        // 1. Get Real Data from Backend
        Warehouse warehouse = DataStore.getInstance().getWarehouse();
        ArrayList<Furniture> allItems = warehouse.listAll(); 

        // 2. Loop through real objects
        for (Furniture item : allItems) {
            // Use 'Section' (e.g. "Chair", "Table") for category filter
            if (categoryFilter == null || item.getsection().equalsIgnoreCase(categoryFilter)) {
                displayFurnitureItem(item);
            }
        }
    }

    private void searchProducts(String searchText) {
        productsPane.getChildren().clear();
        
        Warehouse warehouse = DataStore.getInstance().getWarehouse();
        ArrayList<Furniture> allItems = warehouse.listAll();

        for (Furniture item : allItems) {
            if (item.getname().toLowerCase().contains(searchText)) {
                displayFurnitureItem(item);
            }
        }
    }

    private void filterByPrice(double minPrice, double maxPrice) {
        productsPane.getChildren().clear();
        
        Warehouse warehouse = DataStore.getInstance().getWarehouse();
        ArrayList<Furniture> allItems = warehouse.listAll();

        for (Furniture item : allItems) {
            double p = item.getprice();
            if (p >= minPrice && p <= maxPrice) {
                displayFurnitureItem(item);
            }
        }
    }

    // --- HELPER METHODS ---

    private void displayFurnitureItem(Furniture item) {
        String displayName = item.getname() + " - $" + item.getprice();
        VBox productCard = createProductCard(displayName);
        productsPane.getChildren().add(productCard);
    }

    private void filterByCategory(String category) {
        loadProducts(category);
    }

    private VBox createProductCard(String productName) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: white; -fx-padding: 15; " +
                     "-fx-border-color: #ddd; -fx-border-width: 1;");
        card.setPrefSize(150, 180);

        Label nameLabel = new Label(productName);
        nameLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
        nameLabel.setWrapText(true);
        
        Button addButton = new Button("Add to Cart");
        addButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");
        addButton.setOnAction(e -> addToCart(productName));

        card.getChildren().addAll(nameLabel, addButton);
        return card;
    }

    private void addToCart(String productName) {
        cartItems.add(productName);
        itemCount++;
        
        // Extract price from string (e.g., "Chair - $50.0")
        try {
            String priceStr = productName.substring(productName.indexOf("$") + 1);
            double price = Double.parseDouble(priceStr);
            cartTotal += price;
        } catch (Exception e) {
            System.err.println("Could not parse price from: " + productName);
        }
        
        updateCartDisplay();
    }

    private void updateCartDisplay() {
        cartItemsLabel.setText("Items: " + itemCount);
        cartTotalLabel.setText("Total: $" + String.format("%.2f", cartTotal));
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}