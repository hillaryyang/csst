package lab;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class Controller {
    @FXML private Pane pane;
    @FXML private Label catcher;
    @FXML private Button playButton;
    @FXML private VBox startScreen;

    private List<RandomCircle> cs = new ArrayList<>();
    private List<RandomCircle> captured = new ArrayList<>();
    int ct = 0;

    @FXML
    public void initialize() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.5), e -> {
            if (!cs.isEmpty() && ct == cs.size()) {
                pane.getChildren().removeAll(cs);
                cs.clear(); captured.clear(); ct = 0;

                catcher.setText("You Win!");
                playButton.setText("Play Again");
                if (!pane.getChildren().contains(startScreen)) pane.getChildren().add(startScreen);
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    @FXML
    public void startGame() {
        pane.getChildren().remove(startScreen);
        cs.clear(); captured.clear(); ct = 0;

        int numCircles = 5 + (int)(Math.random() * 11);
        for (int i = 0; i < numCircles; i++) {
            RandomCircle c = new RandomCircle(600, 400); cs.add(c);
            c.setOnMouseClicked(ev -> {
                if (!c.isCaptured()) {
                    c.sendToCenter(600, 400);
                    ct++; captured.add(c);
                    for (RandomCircle a : captured) a.toFront(); // send to front
                }
            });
            pane.getChildren().add(c);
        }
    }
}
