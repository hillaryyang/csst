package lab;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import java.io.IOException;

public class Controller {
    @FXML
    private Pane pane;
    @FXML
    private Label catcher;
    @FXML
    private Button playButton;

    @FXML
    public void initialize() {
        playButton.setOnAction(event -> {
            try {
                Parent game = FXMLLoader.load(getClass().getResource("game.fxml"));
                pane.getScene().setRoot(game);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
}
