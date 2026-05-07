package template;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {
    public static Scene scene;
    @Override

    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/template/main.fxml"));
        Parent p = fxmlLoader.load();
        scene = new Scene(p);
        stage.setScene(scene);
        stage.show();
        Controller controller = (Controller) fxmlLoader.getController();

        //Add key press event handler to the scene here
        scene.setOnKeyPressed(event -> {
            controller.handleKeyPress(event);
        });

    }

    public static void main(String[] args) {
        launch();
    }
}












