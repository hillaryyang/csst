package lab;

import javafx.fxml.FXML;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameController {
    @FXML
    private Pane gamePane;

    @FXML
    public void initialize() {
        Random rand = new Random();
        int randomNum = rand.nextInt(11) + 5;
        List<RandomCircle> list = new ArrayList<>();
        for (int i = 0; i < randomNum; i++) list.add(new RandomCircle(600, 400));
        for (RandomCircle i : list) gamePane.getChildren().add(i);
    }
}
