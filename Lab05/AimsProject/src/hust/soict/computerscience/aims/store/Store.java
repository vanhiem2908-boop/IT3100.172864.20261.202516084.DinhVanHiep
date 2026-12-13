
package hust.soict.computerscience.aims.store;

import java.util.ArrayList;
import hust.soict.computerscience.aims.media.Media;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<>();

    public void addMedia(Media media) {
        if (media == null) return;

        if (itemsInStore.contains(media)) {
            System.out.println("Media already exists.");
        } else {
            itemsInStore.add(media);
            System.out.println("Media added to store.");
        }
    }

    public Media searchMedia(String title) {
        for (Media media : itemsInStore) {
            if (media.getTitle().equalsIgnoreCase(title)) {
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

    public void printStore() {
        System.out.println("*************** STORE ***************");
        for (Media media : itemsInStore) {
            System.out.println(media);
        }
        System.out.println("*************************************");
    }
}
