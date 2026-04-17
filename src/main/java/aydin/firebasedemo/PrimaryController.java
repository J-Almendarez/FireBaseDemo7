package aydin.firebasedemo;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class PrimaryController {
    @FXML
    private TextField ageTextField;
    @FXML
    private TextField nameTextField;
    @FXML
    private TextField phoneTextField;
    @FXML
    private TextArea outputTextArea;
    @FXML
    private Button writeButton;

    private ObservableList<Person> listOfUsers = FXCollections.observableArrayList();

    void initialize() {
        writeButton.setDisable(false);
    }

    @FXML
    void readButtonClicked(ActionEvent event) {
        readFirebase();
    }

    @FXML
    void writeButtonClicked(ActionEvent event) {
        addData();
    }

    @FXML
    private void switchToSecondary() throws IOException {
        DemoApp.setRoot("secondary");
    }

    public void readFirebase() {
        ApiFuture<QuerySnapshot> future = DemoApp.fstore.collection("Persons").get();
        try {
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            if (documents.size() > 0) {
                outputTextArea.clear();
                for (QueryDocumentSnapshot document : documents) {
                    outputTextArea.appendText(document.getData().get("Name") +
                            ", Age: " + document.getData().get("Age") +
                            ", Phone: " + document.getData().get("Phone") + "\n");
                }
            }
        } catch (InterruptedException | ExecutionException ex) {
            ex.printStackTrace();
        }
    }

    public void addData() {
        DocumentReference docRef = DemoApp.fstore.collection("Persons").document(UUID.randomUUID().toString());

        Map<String, Object> data = new HashMap<>();
        data.put("Name", nameTextField.getText());
        data.put("Age", Integer.parseInt(ageTextField.getText()));
        data.put("Phone", phoneTextField.getText());

        ApiFuture<WriteResult> result = docRef.set(data);


        nameTextField.clear();
        ageTextField.clear();
        phoneTextField.clear();
    }

    @FXML
    void registerButtonClicked(ActionEvent event) {

    }
}