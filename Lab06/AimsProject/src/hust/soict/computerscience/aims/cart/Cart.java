package hust.soict.computerscience.aims.cart;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private final ArrayList<Media> itemsOrdered = new ArrayList<>();

    public void addMedia(Media media) {
        if (media == null) {
            System.out.println("Cannot add an empty media item.");
        } else if (itemsOrdered.contains(media)) {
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
        if (itemsOrdered.isEmpty()) {
            System.out.println("The cart is empty.");
        } else {
            for (int i = 0; i < itemsOrdered.size(); i++) {
                System.out.println((i + 1) + ". " + itemsOrdered.get(i));
            }
        }
        System.out.printf("Total cost: %.2f $%n", totalCost());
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
        Collections.sort(itemsOrdered);
    }

    public void sortByCost() {
        Collections.sort(itemsOrdered,
                Comparator.comparing(Media::getCost).reversed()
                        .thenComparing(Media::getTitle, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortDVDsByTitleLengthCost() {
        ArrayList<DigitalVideoDisc> dvds = new ArrayList<>();
        for (Media media : itemsOrdered) {
            if (media instanceof DigitalVideoDisc) {
                dvds.add((DigitalVideoDisc) media);
            }
        }
        dvds.sort(Comparator.comparing(DigitalVideoDisc::getTitle, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Comparator.comparingInt(DigitalVideoDisc::getLength).reversed())
                .thenComparing(DigitalVideoDisc::getCost));
        int dvdIndex = 0;
        for (int i = 0; i < itemsOrdered.size(); i++) {
            if (itemsOrdered.get(i) instanceof DigitalVideoDisc) {
                itemsOrdered.set(i, dvds.get(dvdIndex++));
            }
        }
    }

    public ArrayList<Media> getItemsOrdered() {
        return new ArrayList<>(itemsOrdered);
    }

    public void clear() {
        itemsOrdered.clear();
    }
}
