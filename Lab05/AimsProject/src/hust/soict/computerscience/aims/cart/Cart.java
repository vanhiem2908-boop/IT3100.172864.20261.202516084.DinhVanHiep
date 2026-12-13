package hust.soict.computerscience.aims.cart;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private ArrayList<Media> itemsOrdered = new ArrayList<>();

    public void addMedia(Media media) {
        if (media == null) return;

        if (itemsOrdered.contains(media)) {
            System.out.println("Media already exists in cart.");
        } else if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            System.out.println("Cart is full.");
        } else {
            itemsOrdered.add(media);
            System.out.println("Media added.");
        }
    }

    public void removeMedia(Media media) {
        if (itemsOrdered.remove(media)) {
            System.out.println("Media removed.");
        } else {
            System.out.println("Media not found.");
        }
    }

    public void addDigitalVideoDisc(DigitalVideoDisc disc) {
        addMedia(disc);
    }

    public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
        removeMedia(disc);
    }

    public float totalCost() {
        float total = 0;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }

    public void printCart() {
        System.out.println("***********************CART***********************");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i));
        }
        System.out.println("Total cost: " + totalCost() + " $");
        System.out.println("***************************************************");
    }

    public void searchById(int id) {
        boolean found = false;
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                System.out.println(media);
                found = true;
            }
        }
        if (!found) System.out.println("No media found with this ID.");
    }

    public void searchByTitle(String title) {
        boolean found = false;
        for (Media media : itemsOrdered) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                System.out.println(media);
                found = true;
            }
        }
        if (!found) System.out.println("No media found with this title.");
    }

    public void sortByTitle() {
        Collections.sort(itemsOrdered,
            Comparator.comparing(Media::getTitle)
                .thenComparing(
                    Comparator.comparing(Media::getCost).reversed()
                )
        );
    }

    public void sortByCost() {
        Collections.sort(itemsOrdered,
            Comparator.comparing(Media::getCost).reversed()
                .thenComparing(Media::getTitle)
        );
    }
    public ArrayList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

    public void clear() {
        itemsOrdered.clear();
    }
}
