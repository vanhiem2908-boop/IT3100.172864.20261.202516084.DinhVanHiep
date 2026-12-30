package hust.soict.computerscience.aims.screen.customer.controller;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ItemController {
    @FXML private Label lblTitle;
    @FXML private Label lblCost;
    @FXML private Button btnPlay;
    private Media media;
    private Cart cart;

    public void setData(Media media, Cart cart) {
        this.media = media;
        this.cart = cart;
        lblTitle.setText(media.getTitle());
        lblCost.setText(String.format("%.2f $", media.getCost()));
        btnPlay.setVisible(media instanceof Playable);
        btnPlay.setManaged(media instanceof Playable);
    }
    @FXML private void btnAddToCartClicked() {
        int before = cart.getItemsOrdered().size();
        cart.addMedia(media);
        if (cart.getItemsOrdered().size() == before) showMessage("Cart", "Item was not added (duplicate or cart is full).");
    }
    @FXML private void btnPlayClicked() {
        try { ((Playable) media).play(); }
        catch (PlayerException e) { showMessage("Playback error", e.getMessage()); }
    }
    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION); alert.setTitle(title); alert.setHeaderText(null); alert.setContentText(message); alert.showAndWait();
    }
}
