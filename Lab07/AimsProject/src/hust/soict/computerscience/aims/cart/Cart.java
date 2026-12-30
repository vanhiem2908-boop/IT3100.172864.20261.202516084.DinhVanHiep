package hust.soict.computerscience.aims.cart;

import java.util.Comparator;
import java.util.Collections;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private final ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();

    public void addMedia(Media media) {
        if (media == null || itemsOrdered.contains(media) || itemsOrdered.size() >= MAX_NUMBERS_ORDERED) return;
        itemsOrdered.add(media);
    }

    public void removeMedia(Media media) {
        if (media != null) itemsOrdered.remove(media);
    }

    public void addDigitalVideoDisc(DigitalVideoDisc disc) { addMedia(disc); }
    public void removeDigitalVideoDisc(DigitalVideoDisc disc) { removeMedia(disc); }

    public float totalCost() {
        float total = 0;
        for (Media media : itemsOrdered) total += media.getCost();
        return total;
    }

    public void printCart() {
        System.out.println("***********************CART***********************");
        if (itemsOrdered.isEmpty()) System.out.println("The cart is empty.");
        else for (int i = 0; i < itemsOrdered.size(); i++) System.out.println((i + 1) + ". " + itemsOrdered.get(i));
        System.out.printf("Total cost: %.2f $%n", totalCost());
        System.out.println("***************************************************");
    }

    public void searchById(int id) {
        boolean found = false;
        for (Media media : itemsOrdered) if (media.getId() == id) { System.out.println(media); found = true; }
        if (!found) System.out.println("No media found with this ID.");
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Media media : itemsOrdered) if (media.getTitle().equalsIgnoreCase(title)) { System.out.println(media); found = true; }
        if (!found) System.out.println("No media found with this title.");
    }

    public void sortByTitle() { FXCollections.sort(itemsOrdered); }
    public void sortByCost() {
        FXCollections.sort(itemsOrdered, Comparator.comparing(Media::getCost).reversed()
            .thenComparing(Media::getTitle, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortDVDsByTitleLengthCost() {
        ArrayList<DigitalVideoDisc> dvds = new ArrayList<>();
        for (Media media : itemsOrdered) if (media instanceof DigitalVideoDisc) dvds.add((DigitalVideoDisc) media);
        dvds.sort(Comparator.comparing(DigitalVideoDisc::getTitle, String.CASE_INSENSITIVE_ORDER)
            .thenComparing(Comparator.comparingInt(DigitalVideoDisc::getLength).reversed())
            .thenComparing(DigitalVideoDisc::getCost));
        int index = 0;
        for (int i = 0; i < itemsOrdered.size(); i++) if (itemsOrdered.get(i) instanceof DigitalVideoDisc) itemsOrdered.set(i, dvds.get(index++));
    }

    public ObservableList<Media> getItemsOrdered() { return itemsOrdered; }
    public void clear() { itemsOrdered.clear(); }
}
