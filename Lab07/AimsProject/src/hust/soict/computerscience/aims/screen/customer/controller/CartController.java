package hust.soict.computerscience.aims.screen.customer.controller;

import java.io.IOException;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.store.Store;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class CartController {
    @FXML private TableView<Media> tblMedia;
    @FXML private TableColumn<Media, Integer> colMediaId;
    @FXML private TableColumn<Media, String> colMediaTitle;
    @FXML private TableColumn<Media, String> colMediaCategory;
    @FXML private TableColumn<Media, Float> colMediaCost;
    @FXML private Button btnPlay;
    @FXML private Button btnRemove;
    @FXML private Label costLabel;
    @FXML private TextField tfFilter;
    @FXML private RadioButton radioBtnFilterId;
    @FXML private RadioButton radioBtnFilterTitle;
    private Cart cart;
    private Store store;
    private FilteredList<Media> filteredItems;

    public void setData(Store store, Cart cart) { this.store = store; this.cart = cart; refreshTable(); updateCost(); }
    @FXML private void initialize() {
        colMediaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colMediaCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<>("cost"));
        btnPlay.setVisible(false); btnPlay.setManaged(false);
        btnRemove.setVisible(false); btnRemove.setManaged(false);
        tblMedia.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> {
            boolean selected = newValue != null;
            btnRemove.setVisible(selected); btnRemove.setManaged(selected);
            boolean playable = selected && newValue instanceof Playable;
            btnPlay.setVisible(playable); btnPlay.setManaged(playable);
        });
        tfFilter.textProperty().addListener((obs, oldValue, newValue) -> applyFilter());
        radioBtnFilterId.selectedProperty().addListener((obs, oldValue, newValue) -> applyFilter());
        radioBtnFilterTitle.selectedProperty().addListener((obs, oldValue, newValue) -> applyFilter());
    }
    private void refreshTable() {
        if (cart == null || tblMedia == null) return;
        filteredItems = new FilteredList<>(cart.getItemsOrdered(), p -> true);
        tblMedia.setItems(filteredItems);
        cart.getItemsOrdered().addListener((javafx.collections.ListChangeListener<Media>) change -> updateCost());
    }
    private void applyFilter() {
        if (filteredItems == null) return;
        String query = tfFilter.getText() == null ? "" : tfFilter.getText().trim().toLowerCase();
        filteredItems.setPredicate(media -> query.isEmpty() || (radioBtnFilterId.isSelected()
            ? String.valueOf(media.getId()).contains(query)
            : media.getTitle().toLowerCase().contains(query)));
    }
    private void updateCost() { if (costLabel != null && cart != null) costLabel.setText(String.format("%.2f $", cart.totalCost())); }
    @FXML private void btnPlayPressed() {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media instanceof Playable) try { ((Playable) media).play(); } catch (PlayerException e) { showError(e.getMessage()); }
    }
    @FXML private void btnRemovePressed() {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media != null) { cart.removeMedia(media); tblMedia.getSelectionModel().clearSelection(); updateCost(); }
    }
    @FXML private void btnPlaceOrderPressed() {
        if (cart.getItemsOrdered().isEmpty()) { showInfo("Your cart is empty."); return; }
        cart.clear(); updateCost(); showInfo("Your order has been placed.");
    }
    @FXML private void btnViewStorePressed(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("../view/Store.fxml"));
            Parent root = loader.load();
            ViewStoreController controller = loader.getController(); controller.setData(store, cart);
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root)); stage.setTitle("AIMS - Store");
        } catch (IOException e) { showError(e.getMessage()); }
    }
    private void showInfo(String message) { Alert a = new Alert(Alert.AlertType.INFORMATION, message); a.showAndWait(); }
    private void showError(String message) { Alert a = new Alert(Alert.AlertType.ERROR, message); a.showAndWait(); }
}
