package hust.soict.computerscience.aims.screen.customer;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;
import hust.soict.computerscience.aims.screen.customer.controller.ViewStoreController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AimsCustomer extends Application {
    @Override public void start(Stage stage) throws Exception {
        Store store = new Store();
        Cart cart = new Cart();
        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95));
        store.addMedia(new Book("Java Programming", "Education", 15));
        CompactDisc cd = new CompactDisc("Sample Album", "Music", "Various", "Various Artists", 12.5f);
        cd.addTrack(new Track("Opening", 4)); cd.addTrack(new Track("Finale", 5)); store.addMedia(cd);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("view/Store.fxml"));
        Parent root = loader.load();
        ((ViewStoreController) loader.getController()).setData(store, cart);
        stage.setTitle("AIMS - Store"); stage.setScene(new Scene(root)); stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
