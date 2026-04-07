package lab;

import javafx.fxml.FXML;
import javafx.collections.*;                                                          
import javafx.stage.FileChooser;                                                                
import java.io.*;   
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.*;
import javafx.application.Platform;  
import javafx.scene.control.Alert.AlertType;   
import javafx.scene.layout.Pane;


public class Controller {

    @FXML
    private Button addCart, removeCart;

    @FXML
    private MenuItem checkOut, clearCart, darkTheme, exit, lightTheme, loadBooks;

    @FXML
    private MenuBar menuBar;

    @FXML 
    private ListView<Book> availableBooks, shoppingCart;

    @FXML
    private Pane root;

    private double subtotal = 0;

    @FXML
    void darkTheme(ActionEvent event) {
        setTheme("dark");
    }

    @FXML
    void lightTheme(ActionEvent event) {
        setTheme("light");
    }

    public void setTheme(String theme) {
        root.getStyleClass().set(1, theme);
        addCart.getStyleClass().set(1, "button-" + theme);
        removeCart.getStyleClass().set(1, "button-" + theme);
        availableBooks.getStyleClass().set(1, "list-view-" + theme);
        shoppingCart.getStyleClass().set(1, "list-view-" + theme);
    }

    

    @FXML
    public void initialize() {
        loadBooks.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent t) {
                FileChooser fileChooser = new FileChooser();                                                       
                File projectDirectory = new File(System.getProperty("user.dir"));                                  
                fileChooser.setInitialDirectory(projectDirectory);                                                 

                File f = fileChooser.showOpenDialog(menuBar.getScene().getWindow());
                load(f);
            }
        });

        exit.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent t) {
                Platform.exit();
            }
        });

        clearCart.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent t) {
                shoppingCart.getItems().clear();
            }
        });

        checkOut.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent t) {
                subtotal = 0;

                ObservableList<Book> a = shoppingCart.getItems(); 
                for (Book i : a) subtotal += i.getPrice();
                double tax = subtotal * 0.07;

                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Checkout");
                alert.setHeaderText("Checkout Details");
                alert.setContentText(String.format(

                "%-15s$%-8.2f\n%-15s$%-8.2f\n%-15s$%-8.2f",
                "Subtotal:", subtotal,
                "Tax:", tax,
                "Total:", subtotal + tax));

                alert.showAndWait();
            }
        });

        addCart.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent t) {
                Book selected = availableBooks.getSelectionModel().getSelectedItem();
                if (selected != null) shoppingCart.getItems().add(selected);
            }
        });

        removeCart.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent t) {
                Book selected = shoppingCart.getSelectionModel().getSelectedItem();
                if (selected != null) shoppingCart.getItems().remove(selected);
            }
        });

        //lightTheme.setOnAction(event -> switchLight());
        //darkTheme.setOnAction(event -> switchDark());
    }

    private void load(File f) {
        try (BufferedReader reader = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                availableBooks.getItems().add(new Book(parts[0], Double.parseDouble(parts[1])));
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
