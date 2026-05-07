package template;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Controller {
   @FXML
   private Pane main;

   private Circle circle;

   @FXML
   void initialize() {
      circle = new Circle(300, 300, 20);
      circle.setFill(Color.RED);

      main.getChildren().add(circle);

      circle.setOnMouseClicked(event -> handleCircleClick(event));
   }

   public void handleCircleClick(MouseEvent event) {
      circle.setCenterX(200);
      circle.setCenterY(200);

   }

   public void handleKeyPress(KeyEvent event){
      double x = circle.getCenterX();
      double y = circle.getCenterY();

      if (event.getCode() == KeyCode.UP) circle.setCenterY(y - 10);
      else if (event.getCode() == KeyCode.DOWN) circle.setCenterY(y + 10);
      else if (event.getCode() == KeyCode.LEFT) circle.setCenterX(x - 10);
      else if (event.getCode() == KeyCode.RIGHT) circle.setCenterX(x + 10);
   }
}
