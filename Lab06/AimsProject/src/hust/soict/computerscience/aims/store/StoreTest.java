package hust.soict.computerscience.aims.store;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();
        store.addMedia(new DigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", 87, 19.95));
        store.addMedia(new Book("Java Programming", "Education", 15.0f));
        store.printStore();

        Media found = store.searchMedia("The Lion King");
        if (found != null) {
            System.out.println("Found: " + found);
            store.removeMedia(found);
        }
        store.printStore();
    }
}
