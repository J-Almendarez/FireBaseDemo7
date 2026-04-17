package aydin.firebasedemo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.io.IOException;


public class SignInController {

    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    @FXML
    private void signIn() throws IOException {
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();

        if (email.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please fill in all fields.");
            return;
        }
        //see if user exists
        try {
            DemoApp.fauth.getUserByEmail(email);
            System.out.println("Sign in successful for: " + email);
            DemoApp.setRoot("primary");
        } catch (Exception ex) {
            ex.printStackTrace();
            messageLabel.setText("Invalid email or user not found.");
        }
    }

    @FXML
    private void goBack() throws IOException {
        DemoApp.setRoot("welcome");
    }
}