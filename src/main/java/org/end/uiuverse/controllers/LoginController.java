package org.end.uiuverse.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.end.uiuverse.db.Database;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Enter username and password.");
            errorLabel.setVisible(true);
            return;
        }

        try (Connection conn = Database.getConnection()) {
            String sql = "SELECT password_hash FROM users WHERE username = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, username);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        String hash = rs.getString("password_hash");
                        if (BCrypt.checkpw(password, hash)) {
                            errorLabel.setVisible(false);
                            switchScene("/org/end/uiuverse/dashboard-view.fxml", "DashBoard");
                            System.out.println("Login success!");
                        } else {
                            errorLabel.setText("Invalid username or password.");
                            errorLabel.setVisible(true);
                        }
                    } else {
                        errorLabel.setText("Invalid username or password.");
                        errorLabel.setVisible(true);
                    }
                }
            }
        } catch (SQLException e) {
            errorLabel.setText("Database error: " + e.getMessage());
            errorLabel.setVisible(true);
        }
    }

    @FXML
    private void handleShowSignup() {
        switchScene("/org/end/uiuverse/signup-view.fxml", "Sign Up");
        System.out.println("Show signup screen!");
    }


    private void switchScene(String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Scene scene = new Scene(loader.load(), 1920, 1000);
            Stage stage = (Stage) usernameField.getScene().getWindow(); // Only works if usernameField is still in the scene
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}