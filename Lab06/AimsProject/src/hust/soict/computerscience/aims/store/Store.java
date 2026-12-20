package hust.soict.computerscience.aims.store;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import hust.soict.computerscience.aims.media.Media;

public class Store {
    private final ArrayList<Media> itemsInStore = new ArrayList<>();

    public void addMedia(Media media) {
        if (media == null) {
            System.out.println("Cannot add an empty media item.");
        } else if (itemsInStore.contains(media)) {
            System.out.println("Media already exists in store.");
        } else {
            itemsInStore.add(media);
            System.out.println("Media added to store.");
        }
    }

    public Media searchMedia(String title) {
        if (title == null) return null;
        for (Media media : itemsInStore) {
            if (media.getTitle() != null && media.getTitle().equalsIgnoreCase(title.trim())) {
                return media;
            }
        }
        return null;
    }

    public void removeMedia(Media media) {
        if (itemsInStore.remove(media)) {
            System.out.println("Media removed.");
        } else {
            System.out.println("Media not found.");
        }
    }

    public List<Media> getItemsInStore() {
        return Collections.unmodifiableList(itemsInStore);
    }

    public void printStore() {
        System.out.println("*************** STORE ***************");
        if (itemsInStore.isEmpty()) {
            System.out.println("The store is empty.");
        } else {
            for (Media media : itemsInStore) {
                System.out.println(media);
            }
        }
        System.out.println("*************************************");
    }
}
