package com.furniture;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        // Start at Login
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Login.fxml"));
        Parent root = loader.load();
        
        scene = new Scene(root);
        stage.setTitle("Furniture Store System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // Initialize Dummy Users for Login
        initLoginData();
        
        launch(args);
    }

    private static void initLoginData() {
        // Ensure DataStore exists so LoginController doesn't crash
        DataStore ds = DataStore.getInstance();
        
        // Add a Dummy Customer
        Customer alice = new Customer("alice", "C01", "alice@gmail.com", "123", "Cairo", "010");
        ds.getUsers().add(alice);
    }
}