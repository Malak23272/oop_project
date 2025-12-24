package com.furniture;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginBtn;

    @FXML
    public void handleLogin() {
        String email = emailField.getText();
        String pass = passwordField.getText();

        // 1. Check credentials against DataStore
        User foundUser = null;
        for (User u : DataStore.getInstance().getUsers()) {
            // Simple check (ensure your User class has these getters)
            if (u.getuseremail().equals(email) && u.getuserpassword().equals(pass)) {
                foundUser = u;
                break;
            }
        }

        if (foundUser != null) {
            // 2 Login Success -> Go to Dashboard
            try {
                Parent root = FXMLLoader.load(getClass().getResource("CustomerDashboard.fxml"));
                
                Stage stage = (Stage) loginBtn.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Customer Dashboard");
                
            } catch (IOException e) {
                e.printStackTrace();
                showAlert("Error", "Could not load Dashboard: " + e.getMessage());
            }
            
        } else {
            showAlert("Login Failed", "Invalid email or password.");
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.show();
    }
}