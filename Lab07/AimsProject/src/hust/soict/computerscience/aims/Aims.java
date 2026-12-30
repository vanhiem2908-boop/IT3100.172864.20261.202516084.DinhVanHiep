
package hust.soict.computerscience.aims;

import java.util.Scanner;
import java.util.ArrayList;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.*;
import hust.soict.computerscience.aims.store.Store;
import hust.soict.computerscience.aims.exception.PlayerException;

public class Aims {
    private static Scanner sc = new Scanner(System.in);
    private static Store store = new Store();
    private static Cart cart = new Cart();

    public static void main(String[] args) {
        store.addMedia(new DigitalVideoDisc(
            "The Lion King", "Animation", "Roger Allers", 87, 19.95));
        store.addMedia(new DigitalVideoDisc(
            "Star Wars", "Science Fiction", "George Lucas", 124, 24.95));
        store.addMedia(new Book("Java Programming", "Education", 15));

        int choice;
        do {
            System.out.println("\nAIMS");
            System.out.println("1. View store");
            System.out.println("2. Update store");
            System.out.println("3. See current cart");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: viewStore(); break;
                case 2: updateStore(); break;
                case 3: cartMenu(); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    private static void viewStore() {
        store.printStore();
        System.out.println("1. See media details");
        System.out.println("2. Add media to cart");
        System.out.println("3. Play media");
        System.out.println("4. See cart");
        System.out.println("0. Back");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 0) return;
        if (choice == 4) {
            cartMenu();
            return;
        }

        System.out.print("Enter media title: ");
        String title = sc.nextLine();
        Media media = store.searchMedia(title);

        if (media == null) {
            System.out.println("Media not found.");
            return;
        }

        System.out.println(media);

        if (choice == 2) {
            cart.addMedia(media);
        } else if (choice == 3) {
            if (media instanceof Playable) {
                try { ((Playable) media).play(); } catch (PlayerException e) { System.err.println(e.getMessage()); e.printStackTrace(); }
            } else {
                System.out.println("This media cannot be played.");
            }
        } else if (choice == 1) {
            System.out.println("1. Add to cart");
            System.out.println("2. Play");
            System.out.println("0. Back");
            int option = sc.nextInt();
            sc.nextLine();

            if (option == 1) cart.addMedia(media);
            if (option == 2 && media instanceof Playable) {
                try { ((Playable) media).play(); } catch (PlayerException e) { System.err.println(e.getMessage()); e.printStackTrace(); }
            }
        }
    }

    private static void updateStore() {
        System.out.println("1. Add DVD");
        System.out.println("2. Remove media");
        System.out.println("0. Back");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.print("Title: ");
            String title = sc.nextLine();
            System.out.print("Category: ");
            String category = sc.nextLine();
            System.out.print("Director: ");
            String director = sc.nextLine();
            System.out.print("Length: ");
            int length = sc.nextInt();
            System.out.print("Cost: ");
            double cost = sc.nextDouble();
            sc.nextLine();

            store.addMedia(new DigitalVideoDisc(
                title, category, director, length, cost));
        } else if (choice == 2) {
            System.out.print("Title: ");
            String title = sc.nextLine();
            Media media = store.searchMedia(title);
            if (media != null) store.removeMedia(media);
            else System.out.println("Media not found.");
        }
    }

    private static void cartMenu() {
        cart.printCart();
        System.out.println("1. Filter by ID");
        System.out.println("2. Filter by title");
        System.out.println("3. Sort by title");
        System.out.println("4. Sort by cost");
        System.out.println("5. Remove media");
        System.out.println("6. Play media");
        System.out.println("7. Place order");
        System.out.println("0. Back");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter ID: ");
                cart.searchById(sc.nextInt());
                sc.nextLine();
                break;
            case 2:
                System.out.print("Enter title: ");
                cart.searchByTitle(sc.nextLine());
                break;
            case 3:
                cart.sortByTitle();
                cart.printCart();
                break;
            case 4:
                cart.sortByCost();
                cart.printCart();
                break;
            case 5:
                System.out.print("Enter title: ");
                String title = sc.nextLine();
                Media media = findInCart(title);
                if (media != null) cart.removeMedia(media);
                else System.out.println("Media not found.");
                break;
            case 6:
                System.out.print("Enter title: ");
                Media item = findInCart(sc.nextLine());
                if (item instanceof Playable) {
                    try { ((Playable) item).play(); } catch (PlayerException e) { System.err.println(e.getMessage()); e.printStackTrace(); }
                } else {
                    System.out.println("Media cannot be played or not found.");
                }
                break;
            case 7:
                if (cart.getItemsOrdered().isEmpty()) {
                    System.out.println("Cart is empty.");
                } else {
                    System.out.println("An order has been created!");
                    cart.clear();
                }
                break;
        }
    }

    private static Media findInCart(String title) {
        for (Media media : cart.getItemsOrdered()) {
            if (media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }
}
