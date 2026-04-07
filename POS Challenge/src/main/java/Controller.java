import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.List;
import java.io.DataInputStream;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import java.io.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.Node;

public class Controller {
    @FXML
    private ListView<cafeItem> availableItems;
    @FXML
    private ListView<String> currentOrder;
    @FXML
    private MenuItem loadProductList, logOut, exit;
    @FXML
    private Button addAllergenButton, addButton, removeButton, checkoutButton;
    @FXML
    private TextField quantityBox, allergenBox;

    @FXML
    private void initialize() {
        quantityBox.setText("1");

        try {
            load(new File(System.getProperty("user.dir") + "/menu.bin"));
        } catch (IOException e) {
            System.out.println("Could not auto-load menu.bin: " + e.getMessage());
        }

        loadProductList.setOnAction(new EventHandler<ActionEvent>() {
            public void handle(ActionEvent t) {
                try {
                    FileChooser fileChooser = new FileChooser();
                    File projectDirectory = new File(System.getProperty("user.dir"));
                    fileChooser.setInitialDirectory(projectDirectory);

                    File f = fileChooser.showOpenDialog(null);
                    load(f);
                } catch (IOException e) {
                    System.out.println("Error");
                    return;
                }
            }
        });

        addButton.setOnAction(event -> {
            cafeItem i = availableItems.getSelectionModel().getSelectedItem();

            if (i != null) {
                int quantity = Integer.parseInt(quantityBox.getText());
                double total = quantity * i.getPrice();
                String f = String.format("%s  ×%d  $%.2f", i.getName(), quantity, total);
                currentOrder.getItems().add(f);
                quantityBox.setText("1");

            }
        });

        removeButton.setOnAction(event -> {
            String i = currentOrder.getSelectionModel().getSelectedItem();
            if (i != null) currentOrder.getItems().remove(i);
        });

        addAllergenButton.setOnAction(event -> {
            cafeItem i = availableItems.getSelectionModel().getSelectedItem();
            String a = allergenBox.getText();
            if (i != null && !a.isEmpty()) {
                i.addAllergens(a);
                allergenBox.clear();
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Allergen Warning");
                alert.setHeaderText(null);
                alert.setContentText("Allergen \"" + a + "\" added to " + i.getName() + ".");
                alert.show();
            }
        });
    }

    @FXML
    private void load(File f) throws IOException {
        availableItems.getItems().clear();
        FileInputStream ff = new FileInputStream(f);
        try (DataInputStream dis = new DataInputStream(ff)) {
            while (dis.available() > 0) {
                String s = dis.readUTF();
                double d = dis.readDouble();
                int numAllergens = dis.readInt();
                List<String> allergens = new ArrayList<>();
                for (int i = 0; i < numAllergens; i++) {
                    allergens.add(dis.readUTF());
                }
                availableItems.getItems().add(new cafeItem(s, d, allergens));
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    @FXML
    public void logout(ActionEvent event) {
        try {
            currentOrder.getItems().clear();
            Parent login = FXMLLoader.load(getClass().getResource("/login.fxml"));
            Stage stage = (Stage) logOut.getParentPopup().getOwnerWindow();
            Scene loginScene = new Scene(login);
            stage.setScene(loginScene);
            stage.show();
        } catch (IOException e) {
            System.err.println("Error loading login screen: " + e.getMessage());
        }
    }

    @FXML
    public void exitMenu(ActionEvent event) {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("menu.bin", false))) {
            for (cafeItem item : availableItems.getItems()) {
                dos.writeUTF(item.getName());
                dos.writeDouble(item.getPrice());
                List<String> all = item.getAllergens();

                dos.writeInt(all.size());
                for (String s : all) {dos.writeUTF(s);}
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        Stage stage = (Stage) exit.getParentPopup().getOwnerWindow();
        stage.close();
    }

    @FXML
    public void checkout(ActionEvent event) {
        double subtotal = 0, finalTotal = 0;
        List<String> items = new ArrayList<>();
        for (String i : currentOrder.getItems()) {
            double extractedTotal = Double.parseDouble(i.substring(i.lastIndexOf('$') + 1));
            subtotal += extractedTotal;
            String item = i.split("\\$")[0]; items.add(item);
        }

        double tax = .07 *  subtotal;
        finalTotal = subtotal + tax;
        int id = loginController.id;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(
                getClass().getResource("myAlertStyles.css").toExternalForm()
        );
        dialogPane.getStyleClass().add("my-alert");

        String itemizedList = String.join("\n", items);
        String message = String.format(
                "Order Summary: \n%s\n\n-------------------\nSubtotal: $%.2f\nTax (7%%): $%.2f\nTotal: $%.2f",
                itemizedList, subtotal, tax, finalTotal
        );
        alert.setTitle("Order Summary");
        alert.setHeaderText("Order Details for User ID: " + id);
        alert.setContentText(message);
        alert.showAndWait();

        currentOrder.getItems().clear();

    }
}
