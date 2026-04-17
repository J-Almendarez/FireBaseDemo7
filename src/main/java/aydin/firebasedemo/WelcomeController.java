package aydin.firebasedemo;

import javafx.fxml.FXML;
import java.io.IOException;


public class WelcomeController {

    @FXML
    private void goToRegister() throws IOException {
        DemoApp.setRoot("register");
    }

    @FXML
    private void goToSignIn() throws IOException {
        DemoApp.setRoot("primary");
    }
}