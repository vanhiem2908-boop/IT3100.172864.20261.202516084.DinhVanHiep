package hust.soict.computerscience.aims.screen.customer.controller;

import java.io.IOException;
import java.util.List;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class ViewStoreController {
    @FXML private GridPane gridPane;
    private Store store;
    private Cart cart;

    public ViewStoreController() { }
    public void setData(Store store, Cart cart) { this.store = store; this.cart = cart; populateStore(); }

    private void populateStore() {
        if (gridPane == null || store == null || cart == null) return;
        gridPane.getChildren().clear();
        List<Media> items = store.getItemsInStore();
        for (int i = 0; i < items.size(); i++) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("../view/Item.fxml"));
                Parent item = loader.load();
                ItemController controller = loader.getController();
                controller.setData(items.get(i), cart);
                gridPane.add(item, i % 3, i / 3);
            } catch (IOException e) { showError(e.getMessage()); }
        }
    }
    @FXML private void btnViewCartPressed(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("../view/Cart.fxml"));
            Parent root = loader.load();
            CartController controller = loader.getController();
            controller.setData(store, cart);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("AIMS - Cart");
        } catch (IOException e) { showError(e.getMessage()); }
    }
    private void showError(String message) { Alert a = new Alert(Alert.AlertType.ERROR, message); a.showAndWait(); }
}
