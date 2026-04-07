import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import javafx.scene.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import java.io.*;
import java.util.List;
import java.util.ArrayList;

public class loginController {
    @FXML
    private TextField loginBox;

    @FXML
    private Button loginButton;

    public static int id;

    @FXML
    private void handleButtonClick(ActionEvent event) throws InvalidEmployeeException {
        try {
            id = Integer.parseInt(loginBox.getText());
            if (id < 1000 || id > 9999) {
                throw new InvalidEmployeeException();
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Please enter a valid number.");
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Alert");
            alert.setContentText("Please enter a valid numerical ID.");
            alert.showAndWait();
            return;
        } catch (InvalidEmployeeException e) {
            System.out.println(e.getMessage());
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Alert");
            alert.setContentText("Please make sure you've entered a 4-digit ID.");
            alert.showAndWait();
            return;
        }

        try {
            Parent root = FXMLLoader.load(getClass().getResource("/main.fxml"));
            Scene newScene = new Scene(root);
            Stage window = (Stage)((Node)event.getSource()).getScene().getWindow();
            window.setScene(newScene);
            window.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
